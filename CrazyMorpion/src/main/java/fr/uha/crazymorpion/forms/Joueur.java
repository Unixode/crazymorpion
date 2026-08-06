package fr.uha.crazymorpion.forms;

import jakarta.persistence.*;

@Entity
public class Joueur {
    @Id
    @GeneratedValue
    private Long id;
    private String nom;
    private String couleur;
    private String typeForm;

    @ManyToOne
    private Grille grille;

    public Joueur(String nom, String couleur, String typeForm) {
        this.nom = nom;
        this.couleur = couleur;
        this.typeForm = typeForm;
    }
    public Joueur() {}

    public Grille getGrille() {
        return grille;
    }
    public void setGrille(Grille grille) {
        this.grille = grille;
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
