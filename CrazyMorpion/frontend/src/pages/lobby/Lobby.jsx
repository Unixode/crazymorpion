import "./Lobby.css"
import { useLocation } from "react-router-dom";
import { useEffect, useState } from "react";
const API_URL = process.env.REACT_APP_API_URL

function Lobby(){

    const location = useLocation();
    const { grilleId } = location.state;

    const [joueurData, setJoueurData] = useState({
        couleur: "",
        forme: "",
        nom:"",
    });
    const [joueurs, setJoueurs] = useState([]);

    useEffect(() => {
        fetchJoueurs()
    }, [])

    const fetchJoueurs = async () => {
        const response = await fetch(`${API_URL}/api/grilles/${grilleId}/joueurs`)
        const data = await response.json();
        setJoueurs(data);
    }

    return (
        <h1>CrazyMorpion</h1>
    )
}
export default Lobby;