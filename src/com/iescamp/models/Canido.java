package com.iescamp.models;

public abstract class Canido extends Mamifero{
    private int colmillos;

    public int getColmillos() {
        return colmillos;
    }

    public void setColmillos(int colmillos) {
        this.colmillos = colmillos;
    }

    public Canido(String nombre, String sexo, String pelo, int colmillos) {
        super(nombre, sexo, pelo);
        this.colmillos = colmillos;
    }

    @Override
    public String toString() {
        return "Canido{" +
                super.toString() +
                "colmillos=" + colmillos +
                '}';
    }

    public abstract void aullar();
}
