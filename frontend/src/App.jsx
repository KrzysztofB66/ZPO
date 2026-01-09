import { useEffect, useState } from "react";
import UserHouses from "./components/UserHouses";
import Login from "./components/Login";
import Register from "./components/Register";
import { api } from "./api";
// import "./app.css";

function App() {
  const [view, setView] = useState(localStorage.getItem("token") ? "app" : "login");
  const [me, setMe] = useState(null);

  const loadMe = async () => {
    try {
      const res = await api.get("/me");
      setMe(res.data); // musi zawierać id
    } catch (e) {
      localStorage.removeItem("token");
      setMe(null);
      setView("login");
    }
  };

  useEffect(() => {
    if (view === "app") loadMe();
  }, [view]);

  const logout = () => {
    localStorage.removeItem("token");
    setMe(null);
    setView("login");
  };

  if (view === "login") {
    return (
        <div className="App">
          <h1>Smart House</h1>
          <Login onLoggedIn={() => setView("app")} goRegister={() => setView("register")} />
        </div>
    );
  }

  if (view === "register") {
    return (
        <div className="App">
          <h1>Smart House</h1>
          <Register onRegistered={() => setView("app")} goLogin={() => setView("login")} />
        </div>
    );
  }

  if (!me) {
    return (
        <div className="App">
          <h1>Smart House</h1>
          <p>Ładowanie użytkownika...</p>
        </div>
    );
  }

  return (
      <div className="App">
        <div style={{ display: "flex", justifyContent: "space-between", alignItems: "center" }}>
          <h1>Smart House</h1>
          <div style={{ display: "flex", gap: 12, alignItems: "center" }}>
            <span>{me.email}</span>
            <button onClick={logout}>Wyloguj</button>
          </div>
        </div>

        <UserHouses userId={me.id} />
      </div>
  );
}

export default App;
