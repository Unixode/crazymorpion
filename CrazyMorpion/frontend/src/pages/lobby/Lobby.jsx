import "./Lobby.css"
import { useLocation, useNavigate } from "react-router-dom";
import { useState } from "react";
import Swal from "sweetalert2"
const API_URL = process.env.REACT_APP_API_URL


function Lobby(){

    const location = useLocation();
    const { grilleId, taille: tailleInitiale, joueurs: joueursInitial } = location.state;

    const [joueurData, setJoueurData] = useState({
        couleur: "",
        forme: "",
        nom:"",
    });
    const [joueurs, setJoueurs] = useState(joueursInitial);
    const [loading, setLoading] = useState(false);
    const navigate = useNavigate();

    const handleSubmit = async (e) => {
        e.preventDefault();

        if (!joueurData.nom || !joueurData.couleur || !joueurData.forme) {
            Swal.fire({
                icon: "warning",
                title: "Champs manquant",
                showConfirmButton: false,
                timer: 1000,
            })
            return;
        }

        const couleurPrise = joueurs.some(j => j.couleur === joueurData.couleur);
        if (couleurPrise) {
            Swal.fire({
                icon: "warning",
                title: "Couleur déjà prise !",
                text: "Choisis une autre couleur",
                showConfirmButton: false,
                timer: 2000,
            })
            return;
        }

        try {
            const response = await fetch(`${API_URL}/api/grilles/${grilleId}/joueurs`, {
                method: "POST",
                headers: {'content-type': 'application/json'},
                body: JSON.stringify({nom: joueurData.nom, couleur: joueurData.couleur, typeForm: joueurData.forme}),
            })

            if (response.ok) {
                Swal.fire({
                    icon: "success",
                    title: "Ajout du joueur réussi !",
                    showConfirmButton: false,
                    timer: 2000,
                })
                const newJoueur = await response.json();
                setJoueurs([...joueurs, newJoueur]);
            } else {
                Swal.fire({
                    icon: "error",
                    title: "Oops...",
                    text: "Tu as surement fait une erreur !",
                    showConfirmButton: false,
                    timer: 2000,
                })
            }
        }catch(err) {
            console.log(err);
            Swal.fire({
                icon: "error",
                title: "Oops...",
                text: "Erreur serveur",
                showConfirmButton: false,
                timer: 2000,
            })
        }
    }

    const handleStartGame = () => {
        if((joueurs.length === 2 && tailleInitiale === 3) ||(joueurs.length >= 3 && tailleInitiale === 10) || (joueurs.length >= 6 && tailleInitiale === 20)){
            setLoading(true);
            setTimeout(() => {
                navigate("/jeu", {state : {grilleId: grilleId, joueurs: joueurs, taille: tailleInitiale}})
            }, 2000)
        }
    }

    const handleDeleteJoueur = async (id) => {
        if(!id){
            Swal.fire({
                icon: "warning",
                Text: "Une erreur est survenue lors de la suppression !",
                showConfirmButton: false,
                timer: 1000,
            })
        }
        try{
            const response = await fetch(`${API_URL}/api/joueurs/${id}`, {
                method: "DELETE",
            })
            if (response.ok) {
                Swal.fire({
                    icon: "success",
                    showConfirmButton: false,
                    timer: 1000,
                })
                setJoueurs(joueurs.filter(j => j.id !== id))
            }
        }catch (err){
            console.log(err);
            Swal.fire({
                icon: "error",
                title: "Oops...",
                text: "Erreur est survenue lors de la suppression avec le serveur !",
                showConfirmButton: false,
                timer: 1000,
            })
        }
    }

    return (
        <>
            <h1>CrazyMorpion</h1>
            <div className="lobby-container">
            <div className="create-container">
            <form onSubmit={handleSubmit} className="create-form">
                <div className="form-group">
                    <label htmlFor="Nom">Nom du  crazy joueur</label>
                    <input
                        type="text"
                        id="Nom"
                        value={joueurData.nom}
                        onChange={(e) => setJoueurData({...joueurData, nom: e.target.value})}
                        placeholder="Nom du joueur"
                        disabled={loading}
                    />
                </div>

                <div className="form-group">
                    <label htmlFor="TypeForm">Sélecteur de forme</label>
                    <select
                        value={joueurData.forme}
                        onChange={(e) => setJoueurData({...joueurData, forme: e.target.value})}>
                        <option value="">--Choisir une forme--</option>
                        <option value="Carré">Carré</option>
                        <option value="Rectangle">Rectangle</option>
                        <option value="Cercle">Cercle</option>
                        <option value="Triangle">Triangle</option>
                    </select>
                </div>

                <div className="form-group">
                    <label htmlFor="Couleur">Choisir une couleur</label>
                    <select onChange={(e) => setJoueurData({...joueurData, couleur: e.target.value})}>
                        <option value="">--Couleur--</option>
                        <option value="rouge">Rouge</option>
                        <option value="bleu">Bleu</option>
                        <option value="vert">Vert</option>
                        <option value="jaune">Jaune</option>
                        <option value="violet">Violet</option>
                        <option value="orange">Orange</option>
                        <option value="rose">Rose</option>
                        <option value="cyan">Cyan</option>
                        <option value="marron">Marron</option>
                        <option value="noir">Noir</option>
                    </select>
                </div>

                <button
                    type="submit"
                    className="create-button"
                    disabled={loading}
                >
                    {loading ?  "Creation du joueur" : "Creation du joueur"}
                </button>
            </form>
            </div>
            <div className="player-container">
                {joueurs.map((joueur) => (
                    <div className="player-card" key={joueur.id}>
                        <p>{joueur.nom }</p>
                        <p>{joueur.couleur}</p>
                        <p>{joueur.typeForm}</p>
                        <button onClick={() => handleDeleteJoueur(joueur.id)} className="delete-button">Supprimer</button>
                    </div>
                ))}
            </div>
            </div>
            <button
                className="start-game"
                type="submit"
                disabled={loading}
                onClick={handleStartGame}
            >
                {loading ? "La partie va commencer" : "Lancer la partie"}
            </button>

        </>
    )
}
export default Lobby;