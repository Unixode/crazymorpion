package fr.uha.crazymorpion.dto;

import java.util.List;

public class GrilleResponseDto {
    private int taille;
    private Long index;
    List<JoueurResponseDto> joueurs;

    public GrilleResponseDto(int taille, Long index, List<JoueurResponseDto> joueurs) {
        this.taille = taille;
        this.index = index;
        this.joueurs = joueurs;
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
}
