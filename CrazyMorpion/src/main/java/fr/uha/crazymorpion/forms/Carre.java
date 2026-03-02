package fr.uha.crazymorpion.forms;

public class Carre extends Formes{
    private double cote;

    public Carre(double cote, String couleur) {
        super("Carré", couleur);
        this.cote = cote;
    }
    public double getCote() {
        return cote;
    }
    public void setCote(double cote) {
        this.cote = cote;
    }
    @Override
    public double getAire(){
        return cote*cote;
    }
    @Override
    public double getPerimetre() {
        return cote*4;
    }
    /*
    @Override
    public void afficher() {
        System.out.println("Forme : " + getNom() + " de couleur : " + getCouleur());
        System.out.println("Cote : " + cote);
    }
    */
}
