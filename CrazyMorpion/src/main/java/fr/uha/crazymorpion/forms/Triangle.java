package fr.uha.crazymorpion.forms;

public class Triangle extends Formes {
    private double base;

    public Triangle(double hauteur, double base, String couleur) {
        super("Triangle",  couleur);
        this.base = base;
    }

    public double getBase() {
        return base;
    }
    public void setBase(double base) {
        this.base = base;
    }

    @Override
    public double getAire() {
        return ((Math.sqrt(3))*(base*base))/4;
    }

    @Override
    public double getPerimetre() {
        return base*3;
    }

    @Override
    public void afficher() {
        super.afficher();
        System.out.println("Base : " + base);
    }

}
