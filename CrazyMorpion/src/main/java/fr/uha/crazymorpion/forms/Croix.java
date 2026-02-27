package fr.uha.crazymorpion.forms;

public class Croix extends Formes{
    private double longueur;
    private double largueur;

    public Croix(double longueur, double largueur, String couleur) {
        super("Croix", couleur);
        this.longueur = longueur;
        this.largueur = largueur;
    }

    public double getLongueur() {
        return longueur;
    }
    public void setLongueur(double longueur) {
        this.longueur = longueur;
    }
    public double getLargueur() {
        return largueur;
    }
    public void setLargueur(double largueur) {
        this.largueur = largueur;
    }

    @Override
    public void afficher(){
        System.out.println("Forme : " + getNom() + " de couleur : " + getCouleur());
        System.out.println("Longueur : " + longueur);
        System.out.println("Largueur : " + largueur);
    }

}
