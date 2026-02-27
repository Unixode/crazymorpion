package fr.uha.crazymorpion.forms;

public class Cercle extends Formes {
    private double rayon;

    public Cercle(double rayon, String couleur) {
        super("Cercle",  couleur);
        this.rayon = rayon;
    }
    public double getRayon() {
        return rayon;
    }
    public void setRayon(double rayon) {
        this.rayon = rayon;
    }

    @Override
    public void afficher() {
        System.out.println("Forme : " + getNom() + " de couleur : " + getCouleur());
        System.out.println("Rayon : " + getRayon());
    }
}
