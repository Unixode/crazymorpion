package fr.uha.crazymorpion.dto;

import java.util.List;

public class GrilleResponseDto {
    private int taille;
    private Long index;
    private double aireTotal;
    private double perimetreTotal;
    List<JoueurResponseDto> joueurs;
    List<FormResponseDto> forms;

    public GrilleResponseDto(int taille, Long index, List<JoueurResponseDto> joueurs,  List<FormResponseDto> forms,  double aireTotal, double perimetreTotal) {
        this.taille = taille;
        this.index = index;
        this.joueurs = joueurs;
        this.forms = forms;
        this.aireTotal = aireTotal;
        this.perimetreTotal = perimetreTotal;
    }

    public int getTaille() {
        return taille;
    }
    public void setTaille(int taille) {
        this.taille = taille;
    }

    public Long getIndex() {
        return index;
    }
    public void setIndex(Long index) {
        this.index = index;
    }

    public List<JoueurResponseDto> getJoueurs() {
        return joueurs;
    }
    public void setJoueurs(List<JoueurResponseDto> joueurs) {
        this.joueurs = joueurs;
    }

    public List<FormResponseDto> getForms() {
        return forms;
    }

    public void setForms(List<FormResponseDto> forms) {
        this.forms = forms;
    }

    public double getAireTotal() {
        return aireTotal;
    }
    public void setAireTotal(double aireTotal) {
        this.aireTotal = aireTotal;
    }
    public double getPerimetreTotal() {
        return perimetreTotal;
    }
    public void setPerimetreTotal(double perimetreTotal) {
        this.perimetreTotal = perimetreTotal;
    }
}
