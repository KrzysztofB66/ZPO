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


    const sendCommand = (device, command) => {
        // jeśli OFF - blokuj komendy regulacji (jasność/głośność/temperatura)
        const isOn = device.state === "ON";
        const isRegulation =
            command === "volume_up" ||
            command === "volume_down" ||
            command === "brighten" ||
            command === "dim" ||
            command.startsWith("set ");

        if (!isOn && isRegulation) {
            return; // nic nie rób
        }

        api.post(`/rooms/${roomId}/devices/${device.id}/command`, { command })
        .then(res =>
            setDevices(prev =>
                prev.map(d => d.id === device.id ? res.data : d)
            )
        );
    };

    return (
        <div className={"section"}>
            <h5>Urządzenia</h5>

            {devices.map(d => {
                const isOn = d.state === "ON";

                return (
                    <div key={d.id} className={"device"}>
                        <input
                            value={d.name}
                            onChange={e => renameDevice(d.id, e.target.value)}
                        />
                        <b> ({d.type}) </b>
                        <button className={"danger"} onClick={() => deleteDevice(d.id)}>Usuń</button>

                        <div>
                            <button onClick={() => sendCommand(d, "on")}>
                                ON
                            </button>
                            <button onClick={() => sendCommand(d, "off")}>
                                OFF
                            </button>
                            <span style={{ marginLeft: 8 }}>
                                Stan: <b>{d.state}</b>
                            </span>
                        </div>

                        {d.type === "Light" && (
                            <div>
                                <div>Jasność: {d.brightness}</div>
                                <button disabled={!isOn} onClick={() => sendCommand(d, "brighten")}>+</button>
                                <button disabled={!isOn} onClick={() => sendCommand(d, "dim")}>-</button>
                            </div>
                        )}

                        {d.type === "Thermostat" && (
                            <div>
                                <div>Temperatura: {d.temperature}°C</div>
                                <input
                                    type="number"
                                    min={10}
                                    max={35}
                                    value={d.temperature}
                                    disabled={!isOn}
                                    onChange={e =>
                                        sendCommand(d, `set ${e.target.value}`)
                                    }
                                />
                            </div>
                        )}

                        {d.type === "TV" && (
                            <div>
                                <div>Głośność: {d.volume}</div>
                                <button disabled={!isOn} onClick={() => sendCommand(d, "volume_up")}>+</button>
                                <button disabled={!isOn} onClick={() => sendCommand(d, "volume_down")}>-</button>
                            </div>
                        )}
                    </div>
                );
            })}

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

            <button className={"primary"} onClick={addDevice}>Dodaj urządzenie</button>
        </div>
    );
}
