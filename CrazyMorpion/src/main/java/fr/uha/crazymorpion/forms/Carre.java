package fr.uha.crazymorpion.forms;

import jakarta.persistence.Entity;

@Entity
public class Carre extends Form {
    private double cote;

    public Carre() {}

    public Carre(double cote, String couleur) {
        super("Carré", couleur);
        this.cote = cote;
    }

    public double getCote() {
        return cote;
    }
    public void setCote(double cote) {
        this.cote = cote;
    }

    @Override
    public double getAire(){
        return cote*cote;
    }

    @Override
    public double getPerimetre() {
        return cote*4;
    }

    @Override
    public void deplacer(int ligne, int colonne) {
        this.setLigne(ligne);
        this.setColonne(colonne);
    }

    @Override
    public void afficher() {
        super.afficher();
        System.out.println("Cote : " + cote);
    }

}
