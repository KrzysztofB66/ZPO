import { useState, useEffect } from "react";

function App() {
    const [devices, setDevices] = useState([]);
    const [newDeviceName, setNewDeviceName] = useState("");
    const [newDeviceType, setNewDeviceType] = useState("LIGHT");

    const backendUrl = "http://localhost:8080/devices";

    // Pobieranie wszystkich urządzeń
    const fetchDevices = () => {
        fetch(backendUrl)
            .then(res => res.json())
            .then(data => setDevices(data))
            .catch(err => console.error("Fetch devices error:", err));
    };

    useEffect(() => {
        fetchDevices();
    }, []);

    // Dodawanie nowego urządzenia
    const addDevice = () => {
        if (!newDeviceName) return;

        fetch(backendUrl, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({ name: newDeviceName, type: newDeviceType })
        })
            .then(res => res.json())
            .then(() => {
                setNewDeviceName("");
                fetchDevices();
            })
            .catch(err => console.error("Add device error:", err));
    };

    // Wysyłanie komendy do urządzenia
    const sendCommand = (id, command) => {
        fetch(`${backendUrl}/${id}/command`, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(command)
        })
            .then(res => res.json())
            .then(() => fetchDevices())
            .catch(err => console.error("Send command error:", err));
    };

    return (
        <div style={{ padding: "20px" }}>
            <h1>Smart Home Devices</h1>

            {/* Formularz dodawania urządzenia */}
            <div style={{ marginBottom: "20px" }}>
                <input
                    type="text"
                    placeholder="Device Name"
                    value={newDeviceName}
                    onChange={e => setNewDeviceName(e.target.value)}
                />
                <select value={newDeviceType} onChange={e => setNewDeviceType(e.target.value)}>
                    <option value="LIGHT">Light</option>
                    <option value="TV">TV</option>
                    <option value="THERMOSTAT">Thermostat</option>
                </select>
                <button onClick={addDevice}>Add Device</button>
            </div>

            {/* Lista urządzeń */}
            <ul>
                {devices.map(d => (
                    <li key={d.id} style={{ marginBottom: "10px" }}>
                        <b>{d.name}</b> ({d.type}) - {d.state}
                        <div>
                            <button onClick={() => sendCommand(d.id, "on")}>ON</button>
                            <button onClick={() => sendCommand(d.id, "off")}>OFF</button>
                            {d.type === "LIGHT" && (
                                <>
                                    <button onClick={() => sendCommand(d.id, "brighten")}>Brighten</button>
                                    <button onClick={() => sendCommand(d.id, "dim")}>Dim</button>
                                </>
                            )}
                        </div>
                    </li>
                ))}
            </ul>
        </div>
    );
}

export default App;
