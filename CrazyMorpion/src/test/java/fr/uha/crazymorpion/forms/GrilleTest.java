package fr.uha.crazymorpion.forms;


import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class GrilleTest {

    @Test
    public void given_GrilleComposePlusieursForme_WhenAfficher_ThenRetourneAffichageDesFormes() {

    }

    @Test
    public void given_GrilleComposeUneForme_WhenCalculeAireTotal_ThenRetourneAireTotal(){
        Grille grille = new Grille();
        grille.ajouterForm(new Carre(4,"Vert"));

        double aireCarreTotal = 4*4;
        double aireTotal = grille.aireTotal();

        assertEquals(aireCarreTotal, aireTotal);
    }

    @Test
    public void given_GrilleComposePlusieursFormes_WhenCalculeAireTotal_ThenRetourneAireTotal(){
        Grille grille = new Grille();
        grille.ajouterForm(new Carre(4,"Vert"));
        grille.ajouterForm(new Rectangle(6.5, 4.62,"Rose"));

        double aireGrilleTotal = ((6.5*4.62) + (4*4));
        double aireTotal = grille.aireTotal();

        assertEquals(aireGrilleTotal, aireTotal);
    }

    @Test
    public void given_GrilleComposeUneForme_WhenCalculePerimetreTotal_ThenRetournePerimetreTotal(){
        Grille grille = new Grille();
        grille.ajouterForm(new Cercle(4,"Vert"));

        double perimetreGrilleTotal = 4*2*Math.PI;
        double perimetreTotal = grille.perimetreTotal();

        assertEquals(perimetreGrilleTotal, perimetreTotal, 0.01);
    }

    @Test
    public void given_GrilleComposePlusieursFormes_WhenCalculePerimetreTotal_ThenRetournePerimetreTotal(){
        Grille grille = new Grille();
        grille.ajouterForm(new Cercle(4,"Vert"));
        grille.ajouterForm(new Triangle(6.5,"Rose"));

        double perimetreGrilleTotal = (4*2*Math.PI) + (6.5*3);
        double perimetreTotal = grille.perimetreTotal();

        assertEquals(perimetreGrilleTotal, perimetreTotal, 0.01);
    }

    @Test
    public void given_GrilleVide_WhenVerifieGrilleVide_ThenRetourneTrue(){
        Grille grille = new Grille();

        boolean grilleVide = grille.estVide();

        assertTrue(grilleVide);
    }

    @Test
    public void given_GrillePasVide_WhenVerifieGrillePasVide_ThenRetourneFalse(){
        Grille grille = new Grille();
        grille.ajouterForm(new Cercle(4,"Vert"));

        boolean grilleVide = grille.estVide();

        assertFalse(grilleVide);
    }

    @Test
    public void given_GrilleVide_WhenCalculePerimetreTotal_ThenRetourneZero(){
        Grille grille = new Grille();

        double perimetreGrilleTotal = grille.perimetreTotal();

        assertEquals(0, perimetreGrilleTotal);
    }

    @Test
    public void given_GrilleVide_WhenCalculeAireTotal_ThenRetourneZero(){
        Grille grille = new Grille();

        double aireGrilleTotal = grille.aireTotal();

        assertEquals(0, aireGrilleTotal);
    }
}
