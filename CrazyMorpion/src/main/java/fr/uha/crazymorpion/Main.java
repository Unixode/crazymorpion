package fr.uha.crazymorpion;

import fr.uha.crazymorpion.forms.Carre;
import fr.uha.crazymorpion.forms.Cercle;
import fr.uha.crazymorpion.forms.Croix;
import fr.uha.crazymorpion.forms.Triangle;
import fr.uha.crazymorpion.forms.Formes;

public class Main {
    public static void main(String[] args) {

        Carre carre = new Carre(2, "Vert");
        carre.afficher();
        System.out.println(" ");

        Triangle triangle = new Triangle(4, 4, "Bleu");
        triangle.afficher();
        System.out.println(" ");

        Formes cercle = new Cercle(2, "Jaune");
        cercle.setCouleur("Rose");
        cercle.afficher();
        System.out.println(" ");

        Formes croix = new Croix(5, 2, "Violet");
        croix.afficher();
        System.out.println(" ");
    }
}
