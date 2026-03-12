package fr.uha.crazymorpion.dto;

public class GrilleResponseDto {
    private int taille;
    private int index;

    public GrilleResponseDto(int taille, int index) {
        this.taille = taille;
        this.index = index;
    }

    public int getTaille() {
        return taille;
    }
    public void setTaille(int taille) {
        this.taille = taille;
    }

    public int getIndex() {
        return index;
    }
    public void setIndex(int index) {
        this.index = index;
    }
}
