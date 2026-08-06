package fr.uha.crazymorpion.dto;

public class FormDto {
    private String type;
    private String couleur;
    private Double rayon;
    private Double base;
    private Double cote;
    private Double longueur;
    private Double largeur;
    private int ligne;
    private int colonne;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getCouleur() {
        return couleur;
    }

    public void setCouleur(String couleur) {
        this.couleur = couleur;
    }

    public double getRayon() { return rayon != null ? rayon : 1.0; }

    public void setRayon(Double rayon) {
        this.rayon = rayon;
    }

    public double getBase() { return base != null ? base : 1.0; }

    public void setBase(Double base) {
        this.base = base;
    }

    public double getLongueur() { return longueur != null ? longueur : 1.0; }

    public void setLongueur(Double longueur) {
        this.longueur = longueur;
    }

    public double getCote() { return cote != null ? cote : 1.0; }

    public void setCote(Double cote) {
        this.cote = cote;
    }

    public double getLargeur() { return largeur != null ? largeur : 1.0; }

    public void setLargeur(Double largeur) {
        this.largeur = largeur;
    }

    public int getLigne() {
        return ligne;
    }
    public void setLigne(int ligne){
        this.ligne = ligne;
    }
    public int getColonne() {
        return colonne;
    }
    public void setColonne(int colonne) {
        this.colonne = colonne;
    }
}
