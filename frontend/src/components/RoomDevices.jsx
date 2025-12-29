import { useEffect, useState } from "react";
import { api } from "../api";

export default function RoomDevices({ roomId }) {
    const [devices, setDevices] = useState([]);
    const [name, setName] = useState("");
    const [type, setType] = useState("LIGHT");

    useEffect(() => {
        api.get(`/rooms/${roomId}/devices`)
            .then(res => setDevices(res.data));
    }, [roomId]);

    const addDevice = () => {
        api.post(`/rooms/${roomId}/devices`, { name, type })
            .then(res => setDevices(prev => [...prev, res.data]));
        setName("");
    };

    const deleteDevice = (id) => {
        api.delete(`/rooms/${roomId}/devices/${id}`)
            .then(() => setDevices(prev => prev.filter(d => d.id !== id)));
    };

    const renameDevice = (id, newName) => {
        api.put(`/rooms/${roomId}/devices/${id}`, { name: newName })
            .then(res =>
                setDevices(prev =>
                    prev.map(d => d.id === id ? res.data : d)
                )
            );
    };

    return (
        <div style={{ marginLeft: 20 }}>
            <h5>Urządzenia</h5>

            {devices.map(d => (
                <div key={d.id}>
                    <input
                        value={d.name}
                        onChange={e => renameDevice(d.id, e.target.value)}
                    />
                    <span> ({d.type}) </span>
                    <button onClick={() => deleteDevice(d.id)}>Usuń</button>
                </div>
            ))}

            <input
                placeholder="Nazwa urządzenia"
                value={name}
                onChange={e => setName(e.target.value)}
            />

            <select value={type} onChange={e => setType(e.target.value)}>
                <option value="LIGHT">Light</option>
                <option value="TV">TV</option>
                <option value="THERMOSTAT">Thermostat</option>
            </select>

            <button onClick={addDevice}>Dodaj urządzenie</button>
        </div>
    );
}
