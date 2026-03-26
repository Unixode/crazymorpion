import "./Jeu.css"
import { useLocation } from "react-router-dom";
import { useEffect, useState } from "react";

function Jeu(){

    const [joueurData, setJoueurData] = useState({
        couleur: "",
        forme: "",
        nom:"",
    });

    const location = useLocation();
    const { grilleId } = location.state;


    return (
        <h1>CrazyMorpion</h1>
    )
}
export default Jeu;