import { useEffect, useState } from "react";
import { api } from "../api";
import HouseRooms from "./HouseRooms";

export default function UserHouses({ userId }) {
    const [houses, setHouses] = useState([]);
    const [name, setName] = useState("");
    const [refreshKey, setRefreshKey] = useState(0);

    useEffect(() => {
        api.get(`/houses/${userId}`).then(res => setHouses(res.data));
    }, [userId]);

    const addHouse = () => {
        api.post(`/houses/${userId}`, { name })
            .then(res => setHouses(prev => [...prev, res.data]));
        setName("");
    };

    const deleteHouse = (id) => {
        api.delete(`/houses/${id}`)
            .then(() => setHouses(prev => prev.filter(h => h.id !== id)));
    };

    const renameHouse = (id, newName) => {
        api.put(`/houses/${id}`, { name: newName })
            .then(res =>
                setHouses(prev =>
                    prev.map(h => h.id === id ? res.data : h)
                )
            );
    };

    const nightMode = (houseId) => {
        api.post(`/houses/${houseId}/night-mode`).then(() => {
            setRefreshKey(prev => prev + 1);
        });
    };




    return (
        <div>
            <h2>Domy</h2>

            {houses.map(h => (
                <div key={h.id}>
                    <input
                        value={h.name}
                        onChange={e => renameHouse(h.id, e.target.value)}
                    />
                    <button onClick={() => deleteHouse(h.id)}>Usuń</button>
                    <HouseRooms houseId={h.id} refreshKey={refreshKey} />

                    <button onClick={() => nightMode(h.id)}>Tryb nocny
                    </button>
                </div>
            ))}

            <input
                placeholder="Nazwa domu"
                value={name}
                onChange={e => setName(e.target.value)}
            />
            <button onClick={addHouse}>Dodaj dom</button>



        </div>
    );
}
