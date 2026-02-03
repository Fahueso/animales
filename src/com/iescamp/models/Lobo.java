package com.iescamp.models;

public class Lobo extends Canido{
    public Lobo(String nombre, String sexo, String pelo, int colmillos) {
        super(nombre, sexo, pelo, colmillos);
    }

    @Override
    public void aullar() {
        System.out.println("Así aulla un lobo");
    }

    @Override
    public void alimentarse() {
        System.out.println("Asi comen los lobos");
    }
}
