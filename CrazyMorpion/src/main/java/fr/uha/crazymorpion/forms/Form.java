package fr.uha.crazymorpion.forms;

import jakarta.persistence.*;

@Entity
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public abstract class Form {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "form_seq")
    @SequenceGenerator(name = "form_seq", sequenceName = "form_seq", allocationSize = 1)
    private Long id;
    private String nom;
    private String couleur;
    private int ligne;
    private int colonne;

    protected Form() {}

    public Form(String nom, String couleur) {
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
    public int getLigne() {
        return ligne;
    }
    public void setLigne(int ligne) {
        this.ligne = ligne;
    }
    public int getColonne() {
        return colonne;
    }
    public void setColonne(int colonne) {
        this.colonne = colonne;
    }

    public abstract void deplacer(int ligne, int colonne);

    public abstract double getAire();
    public abstract double getPerimetre();

    public void afficher() {
        System.out.println("Forme " + nom + " de couleur " + couleur);
        System.out.println("Aire : " + getAire());
        System.out.println("Périmètre : " + getPerimetre());
    }
}
