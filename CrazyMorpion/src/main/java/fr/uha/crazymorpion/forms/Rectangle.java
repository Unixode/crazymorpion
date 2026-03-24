package fr.uha.crazymorpion.forms;

import jakarta.persistence.Entity;

@Entity
public class Rectangle extends Form {
    private double longueur;
    private double largeur;

    public Rectangle() {}

    public Rectangle(double longueur, double largeur, String couleur) {
        super("Rectangle", couleur);
        this.longueur = longueur;
        this.largeur = largeur;
    }

    public double getLongueur() {
        return longueur;
    }
    public void setLongueur(double longueur) {
        this.longueur = longueur;
    }
    public double getLargeur() {
        return largeur;
    }
    public void setLargueur(double largeur) {
        this.largeur = largeur;
    }

    @Override
    public double getAire() {
        return largeur * longueur;
    }

    @Override
    public double getPerimetre() {
        return (longueur + largeur)*2;
    }

    @Override
    public void deplacer(int ligne, int colonne) {
        this.setLigne(ligne);
        this.setColonne(colonne);
    }

    @Override
    public void afficher(){
        super.afficher();
        System.out.println("Longueur : " + longueur);
        System.out.println("Largeur : " + largeur);
    }

}
