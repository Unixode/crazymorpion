package fr.uha.crazymorpion.dto;

public class JoueurResponseDto {
    Long id;
    String nom;
    String couleur;
    String typeForm;

    public JoueurResponseDto(Long id, String nom, String couleur, String typeForm) {
        this.id = id;
        this.nom = nom;
        this.couleur = couleur;
        this.typeForm = typeForm;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getTypeForm() {
        return typeForm;
    }

    public void setTypeForm(String typeForm) {
        this.typeForm = typeForm;
    }
}
