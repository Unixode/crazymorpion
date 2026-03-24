package fr.uha.crazymorpion.forms;

import jakarta.persistence.Entity;

@Entity
public class Cercle extends Form {
    private double rayon;

    public Cercle() {}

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
    public double getPerimetre() {
        return rayon*2*Math.PI;
    }

    @Override
    public double getAire(){
        return rayon*rayon*Math.PI;
    }

    @Override
    public void deplacer(int ligne, int colonne) {
        this.setLigne(ligne);
        this.setColonne(colonne);
    }

    @Override
    public void afficher() {
        super.afficher();
        System.out.println("Rayon : " + getRayon());
    }
}
