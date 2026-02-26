package fr.uha.crazymorpion.forms;

public class Croix extends Formes{
    private double longueur;
    private double largueur;

    public Croix(double longueur, double largueur, String couleur) {
        super("Croix", couleur);
        this.longueur = longueur;
        this.largueur = largueur;
    }

}
