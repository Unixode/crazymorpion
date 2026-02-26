package fr.uha.crazymorpion.forms;

public class Formes {
    private String nom;
    private String couleur;

    public Formes(String nom,String couleur) {
        this.nom = nom;
        this.couleur = couleur;
    }

    public void afficher() {
        System.out.println("Forme " + nom + "de " + couleur);
    }
}
