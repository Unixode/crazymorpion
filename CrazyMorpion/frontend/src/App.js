import { BrowserRouter, Routes, Route } from "react-router-dom";
import Accueil from "./pages/accueil/Accueil"
import Resultats from "./pages/Resultats/Resultats"
import Jeu from "./pages/Jeu/Jeu"
import Lobby from "./pages/lobby/Lobby";

function App() {
    return (
        <BrowserRouter>
            <Routes>
                <Route path="/" element={<Accueil />} />
                <Route path="/lobby" element={<Lobby />} />
                <Route path="/jeu" element={<Jeu />} />
                <Route path="/resultats" element={<Resultats />} />
            </Routes>
        </BrowserRouter>
    )
}

export default App;