import { useState } from "react";
import { api } from "../api";

export default function Login({ onLoggedIn, goRegister }) {
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const [err, setErr] = useState("");

  const submit = async (e) => {
    e.preventDefault();
    setErr("");
    try {
      const res = await api.post("/auth/login", { email, password });
      const token = res?.data?.token;
      if (!token) throw new Error("Brak tokena w odpowiedzi");
      localStorage.setItem("token", token);
      onLoggedIn?.();
    } catch (e2) {
      setErr(e2?.response?.data?.message || "Błąd logowania");
    }
  };

  return (
      <div style={{ maxWidth: 420, margin: "40px auto", padding: 16 }}>
        <h2>Logowanie</h2>
        <form onSubmit={submit} style={{ display: "grid", gap: 10 }}>
          <input value={email} onChange={(e) => setEmail(e.target.value)} type="email" placeholder="Email" required />
          <input value={password} onChange={(e) => setPassword(e.target.value)} type="password" placeholder="Hasło" required />
          {err && <div style={{ color: "crimson" }}>{err}</div>}
          <button type="submit">Zaloguj</button>
        </form>

        <div style={{ marginTop: 12 }}>
          Nie masz konta? <button type="button" onClick={goRegister}>Rejestracja</button>
        </div>
      </div>
  );
}
