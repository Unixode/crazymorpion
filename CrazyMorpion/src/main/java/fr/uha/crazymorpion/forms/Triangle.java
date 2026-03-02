package fr.uha.crazymorpion.forms;

public class Triangle extends Formes {
    private double hauteur;
    private double base;

    public Triangle(double hauteur, double base, String couleur) {
        super("Triangle",  couleur);
        this.hauteur = hauteur;
        this.base = base;
    }

    public double getHauteur() {
        return hauteur;
    }
    public void setHauteur(double hauteur) {
        this.hauteur = hauteur;
    }
    public double getBase() {
        return base;
    }
    public void setBase(double base) {
        this.base = base;
    }
    @Override
    public double getAire() {
        return (base*hauteur)/2;
    }
    @Override
    public double getPerimetre() {
        return base*3;
    }
    /*
    @Override
    public void afficher() {
        System.out.println("Forme : " + getNom() + " de couleur : " + getCouleur());
        System.out.println("hauteur de : " + hauteur);
        System.out.println("Base : " + base);
    }
     */
}
