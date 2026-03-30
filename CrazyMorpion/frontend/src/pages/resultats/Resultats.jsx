import "./Resultats.css"
import { useNavigate, useLocation } from "react-router-dom";

function Results() {
    const location = useLocation();
    const {joueurGagnant, aireTotal, perimeter} = location.state;
    const navigate = useNavigate();

    return (
        <>
            <h1>Résultat</h1>
            <div className="resultats">
                {joueurGagnant === "Egalité" ? <h1>Égalité...</h1> : <h1>Victoire de {joueurGagnant}</h1>}
                <p>L'aire total est de {aireTotal?.toFixed(2)}</p>
                <p>Le périmètre total est de {perimeter.toFixed(2)}</p>
                <button className="start-game" onClick={() => navigate("/")}>Retour Menu</button>
            </div>
        </>
    )
}
export default Results;