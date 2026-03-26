package fr.uha.crazymorpion.forms;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Grille {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "grille_seq")
    @SequenceGenerator(name = "grille_seq", sequenceName = "grille_seq", allocationSize = 1)
    private Long id;
    private int taille;

    protected Grille() {}

    public Grille(int taille) {
        this.taille = taille;
    }

    public int getTaille() {
        return taille;
    }

    public void setTaille(int taille) {
        this.taille = taille;
    }

    public Long getId(){
        return id;
    }

    public List<Form> getFormes() {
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

    @OneToMany(cascade = CascadeType.ALL)
    private List<Form> formes = new ArrayList<>();

    @OneToMany(mappedBy = "grille", cascade = CascadeType.ALL)
    private List<Joueur> joueurs = new ArrayList<>();

    public List<Joueur> getJoueurs() {
        return joueurs;
    }
}
