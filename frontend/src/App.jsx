import UserHouses from "./components/UserHouses";
import "./app.css";

function App() {
    const userId = 1; // tymczasowo na sztywno

    return (
        <div className="App">
            <h1>Smart House</h1>
            <UserHouses userId={userId} />
        </div>
    );
}

export default App;
