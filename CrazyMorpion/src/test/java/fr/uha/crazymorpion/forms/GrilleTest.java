package fr.uha.crazymorpion.forms;


import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

public class GrilleTest {
    //objet qui sera utilisé pour récupérer le flux
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();

    //on redirige le system.out pour connecter outContent avec le flux de sortie
    @BeforeEach
    public void setUpStreams() {
        System.setOut(new PrintStream(outContent));
    }

    //libère le flux de sortie
    @AfterEach
    public void restoreStreams() {
        System.setOut(System.out);
    }

    @Test
    public void given_GrilleComposePlusieursForme_WhenAfficher_ThenRetourneAffichageDesFormes() {
        Grille grille = new Grille(10);
        grille.ajouterForm(new Carre(4, "Vert"));

        grille.aff();
        assertEquals("Forme Carré de couleur Vert\nAire : 16.0\nPérimètre : 16.0\nCote : 4.0\nAire total : 16.0\nPérimètre total : 16.0\nGrille : 10*10\n", outContent.toString().replace("\r\n", "\n"));
    }

    @Test
    public void given_GrilleComposeUneForme_WhenCalculeAireTotal_ThenRetourneAireTotal(){
        Grille grille = new Grille(10);
        grille.ajouterForm(new Carre(4,"Vert"));

        double aireCarreTotal = 4*4;
        double aireTotal = grille.getAireTotal();

        assertEquals(aireCarreTotal, aireTotal);
    }

    @Test
    public void given_GrilleComposePlusieursFormes_WhenCalculeAireTotal_ThenRetourneAireTotal(){
        Grille grille = new Grille(10);
        grille.ajouterForm(new Carre(4,"Vert"));
        grille.ajouterForm(new Rectangle(6.5, 4.62,"Rose"));

        double aireGrilleTotal = ((6.5*4.62) + (4*4));
        double aireTotal = grille.getAireTotal();

        assertEquals(aireGrilleTotal, aireTotal);
    }

    @Test
    public void given_GrilleComposeUneForme_WhenCalculePerimetreTotal_ThenRetournePerimetreTotal(){
        Grille grille = new Grille(10);
        grille.ajouterForm(new Cercle(4,"Vert"));

        double perimetreGrilleTotal = 4*2*Math.PI;
        double perimetreTotal = grille.getPerimetreTotal();

        assertEquals(perimetreGrilleTotal, perimetreTotal, 0.01);
    }

    @Test
    public void given_GrilleComposePlusieursFormes_WhenCalculePerimetreTotal_ThenRetournePerimetreTotal(){
        Grille grille = new Grille(10);
        grille.ajouterForm(new Cercle(4,"Vert"));
        grille.ajouterForm(new Triangle(6.5,"Rose"));

        double perimetreGrilleTotal = (4*2*Math.PI) + (6.5*3);
        double perimetreTotal = grille.getPerimetreTotal();

        assertEquals(perimetreGrilleTotal, perimetreTotal, 0.01);
    }

    @Test
    public void given_GrilleVide_WhenVerifieGrilleVide_ThenRetourneTrue(){
        Grille grille = new Grille(10);

        boolean grilleVide = grille.estVide();

        assertTrue(grilleVide);
    }

    @Test
    public void given_GrillePasVide_WhenVerifieGrillePasVide_ThenRetourneFalse(){
        Grille grille = new Grille(10);
        grille.ajouterForm(new Cercle(4,"Vert"));

        boolean grilleVide = grille.estVide();

        assertFalse(grilleVide);
    }

    @Test
    public void given_GrilleVide_WhenCalculePerimetreTotal_ThenRetourneZero(){
        Grille grille = new Grille(10);

        double perimetreGrilleTotal = grille.getPerimetreTotal();

        assertEquals(0, perimetreGrilleTotal);
    }

    @Test
    public void given_GrilleVide_WhenCalculeAireTotal_ThenRetourneZero(){
        Grille grille = new Grille(10);

        double aireGrilleTotal = grille.getAireTotal();

        assertEquals(0, aireGrilleTotal);
    }
}
