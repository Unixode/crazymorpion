import "./Resultats.css"
import { useNavigate, useLocation } from "react-router-dom";

function Results() {
    const location = useLocation();
    const {joueurGagnant} = location.state;
    const navigate = useNavigate();

    return (
        <>
            <h1>Résultat</h1>
            <div className="resultats">
                {joueurGagnant === "Egalité" ? <h1>Égalité...</h1> : <h1>Victoire de {joueurGagnant}</h1>}
                <button className="start-game" onClick={() => navigate("/")}>Retour Menu</button>
            </div>
        </>
    )
}
export default Results;