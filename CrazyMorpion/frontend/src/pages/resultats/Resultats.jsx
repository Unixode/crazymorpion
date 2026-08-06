import "./Resultats.css"
import { useNavigate, useLocation } from "react-router-dom";
import {useEffect, useState} from "react";
const API_URL = process.env.REACT_APP_API_URL

function Results() {
    const location = useLocation();
    const {joueurGagnant, aireTotal, perimeter} = location.state;
    const navigate = useNavigate();
    const [grille, setGrille] = useState([]);

    useEffect(() => {
        getGrilles();
    }, [])

    const getGrilles = async () => {
        const reponse = await fetch(`${API_URL}/api/grilles`);
        const data = await reponse.json();
        if(reponse.ok){
            setGrille(data)
        }
    }

    return (
        <>
            <h1>Résultat</h1>
            <div className="resultats">
                {joueurGagnant === "Egalité" ? <h1>Égalité...</h1> : <h1>Victoire de {joueurGagnant}</h1>}
                <p>L'aire total est de {aireTotal?.toFixed(2)}</p>
                <p>Le périmètre total est de {perimeter.toFixed(2)}</p>
                <div className="composition">
                    <h3>Liste des compositions : </h3>
                    {grille.map((g) => (
                        <div key={g.index} className="composition-card">
                            <p>Grille {g.index} — {g.taille}x{g.taille}</p>
                        </div>
                    ))}
                </div>
                <button className="start-game" onClick={() => navigate("/")}>Retour Menu</button>
            </div>
        </>
    )
}
export default Results;