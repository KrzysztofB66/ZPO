import { useEffect, useState } from "react";
import { api } from "../api";
import HouseRooms from "./HouseRooms";
import HouseSchedule from "./HouseSchedule";

const MODES = ["HOME", "NIGHT", "AWAY", "MOVIE", "ECO"];

export default function UserHouses({ userId }) {
    const [houses, setHouses] = useState([]);
    const [name, setName] = useState("");
    const [modeTrigger, setModeTrigger] = useState(0);

    useEffect(() => {
        api.get(`/houses/${userId}`)
            .then(res => setHouses(res.data));
    }, [userId]);

    useEffect(() => {
        const interval = setInterval(() => {
            api.get(`/houses/${userId}`)
                .then(res => setHouses(res.data));
        }, 10_000);

        return () => clearInterval(interval);
    }, [userId]);

    const setMode = (houseId, mode) => {
        api.post(`/houses/${houseId}/mode`, { mode })
            .then(res => {
                setHouses(prev =>
                    prev.map(h => h.id === houseId ? res.data : h)
                );

                setModeTrigger(prev => prev + 1);
            });
    };

    return (
        <div className="container">
            <h2>Domy</h2>

            {houses.map(h => (
                <div
                    key={h.id} classname="cards">
                    <h3>
                        {h.name}
                        {h.mode && (
                            <span style={{ marginLeft: 10 }}>
                                (tryb: <b>{h.mode}</b>)
                            </span>
                        )}
                    </h3>

                    <div classname="row">
                        {MODES.map(m => (
                            <button
                                key={m}
                                onClick={() => setMode(h.id, m)}
                                style={{
                                    marginRight: 6,
                                    fontWeight: h.mode === m ? "bold" : "normal"
                                }}
                            >
                                {m}
                            </button>
                        ))}
                    </div>

                    <HouseSchedule
                        houseId={h.id}
                        onScheduleChange={() => setModeTrigger(prev => prev + 1)}
                    />

                    <HouseRooms
                        houseId={h.id}
                        modeTrigger={modeTrigger}
                    />
                </div>
            ))}

            <input
                placeholder="Nazwa domu"
                value={name}
                onChange={e => setName(e.target.value)}
            />
            <button
                onClick={() => {
                    api.post(`/houses/${userId}`, { name })
                        .then(res => setHouses(prev => [...prev, res.data]));
                    setName("");
                }}
            >
                Dodaj dom
            </button>
        </div>
    );
}
