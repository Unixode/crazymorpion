import "./Accueil.css"
import {useState} from "react";
import { useNavigate } from "react-router-dom";
import Swal from "sweetalert2";
const API_URL = process.env.REACT_APP_API_URL

function Accueil(){

    const [formData, setFormData] = useState({
        Nom:"",
        TypeForm: "",
        Couleur: "",
        TailleGrille: Number
    })
    const [loading, setLoading] = useState(false);
    const navigate = useNavigate();

    const handleSubmit = async (e) => {
        e.preventDefault();

        if(!formData.Nom || !formData.TypeForm || !formData.Couleur || !formData.TailleGrille){
            Swal.fire({
                icon: "error",
                title: "Champs manquant",
                text: "Oops...un champs est manquant",
                showCancelButton: false,
            })
            return;
        }
        setLoading(true);
        try{
            const grilleResponse = await fetch(`${API_URL}/api/grilles`, {
                method: "POST",
                headers: {'content-type': 'application/json'},
                body: JSON.stringify({taille: formData.TailleGrille})
            })
            const grille = await grilleResponse.json();

            const createJoueur = await fetch(`${API_URL}/api/grilles/${grille.id}/joueurs`, {
                method: "POST",
                headers: {'content-type': 'application/json'},
                body: JSON.stringify({nom: formData.Nom, typeForm: formData.TypeForm, couleur: formData.Couleur}),
            })
            const joueurData = await createJoueur.json();
            if(grilleResponse.ok && createJoueur.ok){
                Swal.fire({
                    icon: "success",
                    title: "Création de la partie réussi",
                    showConfirmButton: false,
                    timer: 2000,
                })
                setTimeout(() => {
                    navigate("/lobby", { state : {grilleId: grille.id, taille: grille.taille, joueurs: [joueurData]}});
                }, 1500);
            }else {
                Swal.fire({
                    icon: "error",
                    title: "Erreur lors de la création de la partie"
                });
            }
        }catch(error){
            Swal.fire({
                icon: "error",
                title: "Erreur",
                text: "Erreur avec le serveur, merci de réessayer plus tard",
                showConfirmButton: false,
            })
        }finally {
            setLoading(false);
        }

    }

    return(
        <>
            <h1>CrazyMorpion</h1>
            <p>Un morpion complètement fou</p>
            <div className="create-container">
                <div className="create-header">
                    <h3>Créer une nouvelle partie</h3>
                </div>
                <form onSubmit={handleSubmit} className="create-form">
                    <div className="form-group">
                        <label htmlFor="Nom">Nom du  crazy joueur</label>
                        <input
                            type="text"
                            id="Nom"
                            value={formData.Nom}
                            onChange={(e) => setFormData({...formData, Nom: e.target.value})}
                            placeholder="Nom du joueur"
                            disabled={loading}
                        />
                    </div>

                    <div className="form-group">
                        <label htmlFor="TypeForm">Sélecteur de forme</label>
                        <select
                           value={formData.TypeForm}
                            onChange={(e) => setFormData({...formData, TypeForm: e.target.value})}>
                            <option value="">--Choisir une forme--</option>
                            <option value="Carré">Carré</option>
                            <option value="Rectangle">Rectangle</option>
                            <option value="Cercle">Cercle</option>
                            <option value="Triangle">Triangle</option>
                        </select>
                    </div>

                    <div className="form-group">
                        <label htmlFor="Couleur">Choisir une couleur</label>
                        <select onChange={(e) => setFormData({...formData, Couleur: e.target.value})}>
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

                    <div className="form-group">
                        <label htmlFor="TailleGrille">Dimension de l'arène</label>
                        <select onChange={(e) => setFormData({...formData, TailleGrille: Number(e.target.value)})}>
                            <option value="">--Taille de la grille--</option>
                            <option value={3}>3x3</option>
                            <option value={10}>10x10</option>
                            <option value={20}>20x20</option>
                        </select>
                    </div>

                    <button
                        type="submit"
                        className="create-button"
                        disabled={loading}
                    >
                        {loading ?  "Lancement de la partie" : "Creation de la partie"}
                    </button>
                </form>
            </div>
        </>
    )
}

export default Accueil;