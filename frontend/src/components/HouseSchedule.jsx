import { useEffect, useState } from "react";
import { api } from "../api";

const MODES = ["HOME", "NIGHT", "AWAY", "MOVIE", "ECO"];

export default function HouseSchedule({ houseId, onScheduleChange }) {
    const [schedules, setSchedules] = useState([]);
    const [time, setTime] = useState("22:00");
    const [mode, setMode] = useState("NIGHT");

    useEffect(() => {
        api.get(`/houses/${houseId}/schedules`)
            .then(res => setSchedules(res.data));
    }, [houseId]);

    const addSchedule = () => {
        api.post(`/houses/${houseId}/schedules`, {
            time,
            mode
        }).then(res => {
            setSchedules(prev => [...prev, res.data]);
            onScheduleChange();
        });
    };

    const deleteSchedule = (id) => {
        api.delete(`/houses/${houseId}/schedules/${id}`)
            .then(() => {
                setSchedules(prev => prev.filter(s => s.id !== id));
                onScheduleChange();
            });
    };


    return (
        <div className={"section"}>
            <h4>Harmonogram</h4>

            {schedules.map(s => (
                <div key={s.id} className={"row space"}>
                     {s.time} → <b>{s.mode}</b>
                    <button className={"danger"} onClick={() => deleteSchedule(s.id)} style={{ marginLeft: 6 }}>
                        Usuń
                    </button>
                </div>
            ))}


            <div className={"row"}>
                <input
                    type="time"
                    value={time}
                    onChange={e => setTime(e.target.value)}
                />

                <select
                    value={mode}
                    onChange={e => setMode(e.target.value)}
                    style={{ marginLeft: 6 }}
                >
                    {MODES.map(m => (
                        <option key={m} value={m}>{m}</option>
                    ))}
                </select>

                <button className={"primary"} onClick={addSchedule} style={{ marginLeft: 6 }}>
                    Dodaj
                </button>
            </div>
        </div>
    );
}
