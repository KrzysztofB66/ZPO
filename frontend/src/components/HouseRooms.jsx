import { useEffect, useState } from "react";
import { api } from "../api";
import RoomDevices from "./RoomDevices";

export default function HouseRooms({ houseId, modeTrigger }) {
    const [rooms, setRooms] = useState([]);
    const [name, setName] = useState("");

    useEffect(() => {
        api.get(`/houses/${houseId}/rooms`)
            .then(res => setRooms(res.data));
    }, [houseId, modeTrigger]);

    const addRoom = () => {
        api.post(`/houses/${houseId}/rooms`, { name })
            .then(res => setRooms(prev => [...prev, res.data]));
        setName("");
    };

    const deleteRoom = (roomId) => {
        api.delete(`/houses/${houseId}/rooms/${roomId}`)
            .then(() => setRooms(prev => prev.filter(r => r.id !== roomId)));
    };

    const renameRoom = (roomId, newName) => {
        api.put(`/houses/${houseId}/rooms/${roomId}`, { name: newName })
            .then(res =>
                setRooms(prev =>
                    prev.map(r => r.id === roomId ? res.data : r)
                )
            );
    };

    return (
        <div className={"section"}>
            <h4>Pokoje</h4>

            {rooms.map(r => (
                <div key={r.id} className={"card"}>
                    <input
                        value={r.name}
                        onChange={e => renameRoom(r.id, e.target.value)}
                    />
                    <button className={"danger"} onClick={() => deleteRoom(r.id)}>Usuń</button>

                    <RoomDevices
                        roomId={r.id}
                        modeTrigger={modeTrigger}
                    />
                </div>
            ))}

            <input
                placeholder="Nazwa pokoju"
                value={name}
                onChange={e => setName(e.target.value)}
            />
            <button className={"primary"} onClick={addRoom}>Dodaj pokój</button>
        </div>
    );
}
