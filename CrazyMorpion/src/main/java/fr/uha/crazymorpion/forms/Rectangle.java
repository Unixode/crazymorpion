package fr.uha.crazymorpion.forms;

public class Rectangle extends Form {
    private double longueur;
    private double largueur;

    public Rectangle(double longueur, double largueur, String couleur) {
        super("Rectangle", couleur);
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
    public double getAire() {
        return largueur * longueur;
    }

    @Override
    public double getPerimetre() {
        return (longueur + largueur)*2;
    }

    @Override
    public void afficher(){
        super.afficher();
        System.out.println("Longueur : " + longueur);
        System.out.println("Largueur : " + largueur);
    }

}
