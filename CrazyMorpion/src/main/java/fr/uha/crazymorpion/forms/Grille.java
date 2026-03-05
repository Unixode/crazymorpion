package fr.uha.crazymorpion.forms;

import java.util.ArrayList;

public class Grille {
    private ArrayList<Form> formes;

    public Grille() {
        this.formes = new ArrayList<>();
    }

    public void ajouterForm(Form form) {
        this.formes.add(form);
    }

    public double aireTotal(){
        double total = 0;
        for(Form f : formes){
            total += f.getAire();
        }
        return total;
    }

    public double perimetreTotal(){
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
            System.out.println("Forme : " + f.getNom());
            System.out.println("Couleur : " + f.getCouleur());
            System.out.println("Aire : " + f.getAire());
            System.out.println("Périmètre : " + f.getPerimetre() + "\n");
        }
        System.out.println("Aire total : " + aireTotal());
        System.out.println("Périmètre total : " + perimetreTotal());
    }
}
