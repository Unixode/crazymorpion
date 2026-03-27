import "./Jeu.css"
import { useLocation, useNavigate } from "react-router-dom";
import { useEffect, useState } from "react";
import Swal from "sweetalert2";
import FormeDisplay from "../../components/svg/FormeDisplay";
const API = process.env.REACT_APP_API_URL;

function Jeu(){

    const [joueurs, setJoueurs] = useState([]);
    const [taille, setTaille] = useState(0)
    const [formes, setFormes] = useState([])
    const [joueurActuels, setJoueurActuels] = useState(0)
    const navigate = useNavigate();

    const location = useLocation();
    const { grilleId } = location.state;

    useEffect(()=>{
        fetchGrilles();
    }, [])

    const fetchGrilles = async () => {
        try {
            const response = await fetch(`${API}/api/grilles/${grilleId}`);
            const data = await response.json();
            setTaille(data.taille);
            setJoueurs(data.joueurs)
            setFormes(data.forms)
        }catch(err){
            Swal.fire({
                icon: 'error',
                title: 'Oops...',
                text: 'Une erreur est survenue avec le serveur',
            })
        }
    }

    const handleClick = async (ligne, colonne) => {
        const caseOccupee = formes.find(f => f.ligne === ligne && f.colonne === colonne);
        if(caseOccupee) return;
        const joueur = joueurs[joueurActuels]

        try{
            const response = await fetch(`${API}/api/grilles/${grilleId}/forme`, {
                method: "POST",
                headers: {"Content-Type": "application/json"},
                body: JSON.stringify({type : joueur.typeForm, couleur: joueur.couleur, ligne: ligne, colonne: colonne}),
            });
            const data = await response.json();
            if(response.ok){
                if(joueurActuels +1 >= joueurs.length){
                    setJoueurActuels(0);
                    setFormes(data.forms)
                }else{
                    setJoueurActuels(joueurActuels +1)
                    setFormes(data.forms)
                }

            }
        }catch(err){
            Swal.fire({
                icon: 'error',
                title: 'Oops...',
                text: 'Une erreur est survenue avec le serveur',
                showConfirmButton: false,
                timer: 1000,
            })
        }

        try{
            const r = await fetch(`${API}/api/grilles/${grilleId}/victoire`)
            const resultat = await r.text();
            if(r.ok){
                if (resultat === "egalite"){
                    navigate("/resultats", { state: { joueurGagnant: "Egalité" } });
                }else if(resultat){
                    const gagnant = joueurs.find(j => j.couleur === resultat);
                    navigate("/resultats", { state: { joueurGagnant: gagnant.nom } })
                }
            }
        }catch(err){
            Swal.fire({
                icon: 'error',
                title: 'Oops...',
                text: 'Une erreur est survenue avec le serveur',
                showConfirmButton: false,
                timer: 1000,
            })
        }
    }

    const couleurCSS = {
        "rouge": "#ff0000",
        "bleu": "#0000ff",
        "vert": "#00cc00",
        "jaune": "#ffff00",
        "violet": "#800080",
        "orange": "#ff8800",
        "rose": "#ff69b4",
        "cyan": "#00ffff",
        "marron": "#8b4513",
        "noir": "#333333"
    }

    const tailleCase = taille === 3 ? 100 : taille === 10 ? 50 : 30;

    return (
        <>
            <h1>CrazyMorpion</h1>
            <p>Tour de : {joueurs[joueurActuels]?.nom}</p>
            <div className="grille" style={{gridTemplateColumns: `repeat(${taille}, 1fr)`}}>
                {Array.from({length: taille}, (_, ligne) =>
                    Array.from({length: taille}, (_, colonne) => {
                        const forme = formes.find(f => f.ligne === ligne && f.colonne === colonne);
                        return (
                            <div
                                key={`${ligne}-${colonne}`}
                                className="case"
                                style={{width: `${tailleCase}px`, height: `${tailleCase}px`}}
                                onClick={() => handleClick(ligne, colonne)}
                            >
                                {forme ? <FormeDisplay type={forme.type} couleur={couleurCSS[forme.couleur]} taille={tailleCase} /> : ""}
                            </div>
                        )
                    })
                )}
            </div>
        </>
    )
}
export default Jeu;