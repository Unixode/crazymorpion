package fr.uha.crazymorpion.forms;

import java.util.ArrayList;

public class Grille {
    private ArrayList<Form> formes;
    private int taille;

    public Grille(int taille) {
        this.taille = taille;
        this.formes = new ArrayList<>();
    }

    public int getTaille() {
        return taille;
    }

    public ArrayList<Form> getFormes() {
        return formes;
    }

    public void ajouterForm(Form form) {
        this.formes.add(form);
    }

    public double getAireTotal(){
        double total = 0;
        for(Form f : formes){
            total += f.getAire();
        }
        return total;
    }

    public double getPerimetreTotal(){
        double total = 0;
        for(Form f : formes){
            total += f.getPerimetre();
        }
        return total;
    }

    public boolean estVide(){
        return this.formes.isEmpty();
    }

    public void aff() {
        for (Form f : formes) {
            f.afficher();
        }
        System.out.println("Aire total : " + getAireTotal());
        System.out.println("Périmètre total : " + getPerimetreTotal());
        System.out.println("Grille : " + taille + "*" + taille);
    }
}
