package fr.uha.crazymorpion.forms;

public abstract class Formes {
    private String nom;
    private String couleur;

    public Formes(String nom,String couleur) {
        this.nom = nom;
        this.couleur = couleur;
    }
    public String getNom() {
        return nom;
    }
    public void setNom(String nom) {
        this.nom = nom;
    }
    public String getCouleur() {
        return couleur;
    }
    public void setCouleur(String couleur) {
        this.couleur = couleur;
    }

    public abstract double getAire();
    public abstract double getPerimetre();

    public void afficher() {
        System.out.println("Forme " + nom + " de couleur " + couleur);
        System.out.println("Aire : " + getAire());
        System.out.println("Périmètre : " + getPerimetre());
    }
}
