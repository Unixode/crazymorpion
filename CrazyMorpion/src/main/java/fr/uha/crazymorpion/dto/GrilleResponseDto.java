package fr.uha.crazymorpion.dto;

public class GrilleResponseDto {
    private int taille;
    private Long index;

    public GrilleResponseDto(int taille, Long index) {
        this.taille = taille;
        this.index = index;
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
}
