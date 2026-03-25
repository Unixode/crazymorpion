import "./Jeu.css"
import { useLocation } from "react-router-dom";

function Jeu(){

    const location = useLocation();
    const { grilleId } = location.state;


    return (
        <h1>Jeu</h1>
    )
}
export default Jeu;