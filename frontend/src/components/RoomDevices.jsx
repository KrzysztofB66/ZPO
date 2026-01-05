import { useEffect, useState } from "react";
import { api } from "../api";

export default function RoomDevices({ roomId, modeTrigger }) {
    const [devices, setDevices] = useState([]);
    const [name, setName] = useState("");
    const [type, setType] = useState("LIGHT");

    useEffect(() => {
        api.get(`/rooms/${roomId}/devices`)
            .then(res => setDevices(res.data));
    }, [roomId, modeTrigger]);


    const addDevice = () => {
        if (!name.trim()) return;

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

    // ----------------- STEROWANIE -----------------

    const sendCommand = (deviceId, command) => {
        api.post(`/rooms/${roomId}/devices/${deviceId}/command`, { command })
            .then(res =>
                setDevices(prev =>
                    prev.map(d => d.id === deviceId ? res.data : d)
                )
            );
    };

    return (
        <div style={{ marginLeft: 20 }}>
            <h5>Urządzenia</h5>

            {devices.map(d => (
                <div
                    key={d.id}
                    style={{
                        border: "1px solid #ccc",
                        padding: 8,
                        marginBottom: 8
                    }}
                >
                    {/* nazwa */}
                    <input
                        value={d.name}
                        onChange={e => renameDevice(d.id, e.target.value)}
                    />
                    <b> ({d.type}) </b>
                    <button onClick={() => deleteDevice(d.id)}>Usuń</button>

                    {/* on/off */}
                    <div>
                        <button onClick={() => sendCommand(d.id, "on")}>
                            ON
                        </button>
                        <button onClick={() => sendCommand(d.id, "off")}>
                            OFF
                        </button>
                        <span style={{ marginLeft: 8 }}>
                            Stan: <b>{d.state}</b>
                        </span>
                    </div>

                    {/* LIGHT */}
                    {d.type === "Light" && (
                        <div>
                            <div>Jasność: {d.brightness}</div>
                            <button onClick={() => sendCommand(d.id, "brighten")}>+</button>
                            <button onClick={() => sendCommand(d.id, "dim")}>-</button>
                        </div>
                    )}

                    {/* THERMOSTAT */}
                    {d.type === "Thermostat" && (
                        <div>
                            <div>Temperatura: {d.temperature}°C</div>
                            <input
                                type="number"
                                min={10}
                                max={35}
                                value={d.temperature}
                                onChange={e =>
                                    sendCommand(d.id, `set ${e.target.value}`)
                                }
                            />
                        </div>
                    )}

                    {/* TV */}
                    {d.type === "TV" && (
                        <div>
                            <div>Głośność: {d.volume}</div>
                            <button onClick={() => sendCommand(d.id, "volume_up")}>+</button>
                            <button onClick={() => sendCommand(d.id, "volume_down")}>-</button>
                        </div>
                    )}
                </div>
            ))}

            {/* DODAWANIE */}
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
