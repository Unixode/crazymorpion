package fr.uha.crazymorpion.forms;

import jakarta.persistence.Entity;

@Entity
public class Triangle extends Form {
    private double base;

    public Triangle() {}

    public Triangle(double base, String couleur) {
        super("Triangle",  couleur);
        this.base = base;
    }

    public double getBase() {
        return base;
    }
    public void setBase(double base) {
        this.base = base;
    }

    @Override
    public double getAire() {
        return ((Math.sqrt(3))*(base*base))/4;
    }

    @Override
    public double getPerimetre() {
        return base*3;
    }

    @Override
    public void deplacer(int ligne,  int colonne) {
        this.setLigne(ligne);
        this.setColonne(colonne);
    }

    @Override
    public void afficher() {
        super.afficher();
        System.out.println("Base : " + base);
    }

}
