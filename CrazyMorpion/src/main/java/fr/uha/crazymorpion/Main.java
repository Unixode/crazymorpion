package fr.uha.crazymorpion;

import fr.uha.crazymorpion.forms.Carre;
import fr.uha.crazymorpion.forms.Grille;
import fr.uha.crazymorpion.forms.Cercle;
import fr.uha.crazymorpion.forms.Triangle;
import fr.uha.crazymorpion.forms.Rectangle;

public class Main {
    public static void main(String[] args) {

        Grille grille = new Grille(10);

        grille.ajouterForm(new Carre(4, "Rouge"));
        grille.ajouterForm(new Cercle(12.6, "Vert"));
        grille.ajouterForm(new Triangle(45, "Violet"));
        grille.ajouterForm(new Rectangle(34.78, 28.9, "Rose"));

        grille.aff();
    }
}
