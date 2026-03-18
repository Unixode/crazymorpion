package fr.uha.crazymorpion.entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class GrilleEntity {
    @Id
    @GeneratedValue Long id;
    private int taille;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getTaille() {
        return taille;
    }

    public void setTaille(int taille) {
        this.taille = taille;
    }

    @OneToMany(cascade = CascadeType.ALL)
    private List<FormEntity> formes = new ArrayList<>();
    public List<FormEntity> getFormes() {
        return formes;
    }
    public void setFormes(List<FormEntity> formes) {
        this.formes = formes;
    }
}
