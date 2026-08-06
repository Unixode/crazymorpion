function FormeDisplay({ type, couleur, taille }) {
    switch (type) {
        case "Carré":
            return (
                <svg width={taille}  height={taille} viewBox="0 0 30 30">
                    <rect x="2" y="2" width="26" height="26" fill={couleur} />
                </svg>
            );
        case "Cercle":
            return (
                <svg width={taille}  height={taille}  viewBox="0 0 30 30">
                    <circle cx="15" cy="15" r="13" fill={couleur} />
                </svg>
            );
        case "Triangle":
            return (
                <svg width={taille}  height={taille} viewBox="0 0 30 30">
                    <polygon points="15,2 28,28 2,28" fill={couleur} />
                </svg>
            );
        case "Rectangle":
            return (
                <svg width={taille}  height={taille}  viewBox="0 0 30 30">
                    <rect x="2" y="7" width="26" height="16" fill={couleur} />
                </svg>
            );
        default:
            return null;
    }
}

export default FormeDisplay;