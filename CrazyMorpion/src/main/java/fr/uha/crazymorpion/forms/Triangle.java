package fr.uha.crazymorpion.forms;

public class Triangle extends Formes {
    private double hauteur;
    private double base;

    public Triangle(double hauteur, double base, String couleur) {
        super("Triangle",  couleur);
        this.hauteur = hauteur;
        this.base = base;
    }
}
