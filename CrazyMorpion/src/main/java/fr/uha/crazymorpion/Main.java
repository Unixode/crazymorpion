package fr.uha.crazymorpion;

import fr.uha.crazymorpion.forms.Carre;
import fr.uha.crazymorpion.forms.Cercle;
import fr.uha.crazymorpion.forms.Croix;
import fr.uha.crazymorpion.forms.Triangle;

public class Main {
    public static void main(String[] args) {

        Carre carre = new Carre(2, "Vert");
        carre.afficher();
        carre.setCote(4);
        System.out.println("de coté " + carre.getCote());
        System.out.println(" ");

        Triangle triangle = new Triangle(4, 4, "Bleu");
        triangle.afficher();
        triangle.setHauteur(5);
        triangle.setBase(3);
        System.out.println("hauteur de " + triangle.getHauteur());
        System.out.println("avec une base de " +  triangle.getBase());
        System.out.println(" ");

        Cercle cercle = new Cercle(2, "Jaune");
        cercle.setCouleur("Rose");
        cercle.afficher();
        cercle.setRayon(4);
        System.out.println("rayon de " + cercle.getRayon());
        System.out.println(" ");

        Croix croix = new Croix(5, 2, "Violet");
        croix.afficher();
        croix.setLongueur(6);
        croix.setLargueur(4);
        System.out.println("longueur de " + croix.getLongueur());
        System.out.println("largueur de " + croix.getLargueur());
    }
}
