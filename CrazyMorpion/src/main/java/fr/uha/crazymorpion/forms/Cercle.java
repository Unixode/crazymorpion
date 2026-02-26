package fr.uha.crazymorpion.forms;

public class Cercle extends Formes {
    private double rayon;
    public Cercle(double rayon, String couleur) {
        super("Cercle",  couleur);
        this.rayon = rayon;
    }
}
