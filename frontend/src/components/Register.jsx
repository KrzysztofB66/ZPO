import { useState } from "react";
import { api } from "../api";

export default function Register({ onRegistered, goLogin }) {
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const [name, setName] = useState("");
  const [surname, setSurname] = useState("");
  const [err, setErr] = useState("");

  const submit = async (e) => {
    e.preventDefault();
    setErr("");
    try {
      const res = await api.post("/auth/register", { email, password, name, surname });
      const token = res?.data?.token;
      if (!token) throw new Error("Brak tokena w odpowiedzi");
      localStorage.setItem("token", token);
      onRegistered?.();
    } catch (e2) {
      setErr(e2?.response?.data?.message || "Błąd rejestracji");
    }
  };

  return (
      <div style={{ maxWidth: 420, margin: "40px auto", padding: 16 }}>
        <h2>Rejestracja</h2>
        <form onSubmit={submit} style={{ display: "grid", gap: 10 }}>
          <input value={email} onChange={(e) => setEmail(e.target.value)} type="email" placeholder="Email" required />
          <input value={password} onChange={(e) => setPassword(e.target.value)} type="password" placeholder="Hasło" required />
          <input value={name} onChange={(e) => setName(e.target.value)} placeholder="Imię (opcjonalnie)" />
          <input value={surname} onChange={(e) => setSurname(e.target.value)} placeholder="Nazwisko (opcjonalnie)" />
          {err && <div style={{ color: "crimson" }}>{err}</div>}
          <button type="submit">Zarejestruj</button>
        </form>

        <div style={{ marginTop: 12 }}>
          Masz konto? <button type="button" onClick={goLogin}>Logowanie</button>
        </div>
      </div>
  );
}
