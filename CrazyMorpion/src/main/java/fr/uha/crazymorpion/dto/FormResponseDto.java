package fr.uha.crazymorpion.dto;

public class FormResponseDto {
    private String type;
    private String couleur;
    private int ligne;
    private int colonne;

    public FormResponseDto(String type, String couleur, int ligne, int colonne) {
        this.type = type;
        this.couleur = couleur;
        this.ligne = ligne;
        this.colonne = colonne;
    }

    public String getCouleur() {
        return couleur;
    }

    public void setCouleur(String couleur) {
        this.couleur = couleur;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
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
}
