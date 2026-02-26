package fr.uha.crazymorpion;

import fr.uha.crazymorpion.forms.Carre;
import fr.uha.crazymorpion.forms.Cercle;
import fr.uha.crazymorpion.forms.Croix;
import fr.uha.crazymorpion.forms.Triangle;

public class Main {
    public static void main(String[] args) {

        Carre carre = new Carre(2, "Vert");
        carre.afficher();

        Triangle triangle = new Triangle(4, 4, "Bleu");
        triangle.afficher();

        Cercle cercle = new Cercle(2, "Jaune");
        cercle.afficher();

        Croix croix = new Croix(2, 5, "Violet");
        croix.afficher();

    }
}
