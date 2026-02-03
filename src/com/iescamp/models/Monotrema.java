package com.iescamp.models;

public class Monotrema extends Mamifero{

    public Monotrema(String nombre, String sexo, String pelo) {
        super(nombre, sexo, pelo);
    }

    @Override
    public void alimentarse() {
        System.out.println("Asi se alimenta un monotrema");
    }

    @Override
    public boolean isViviparo(){
        return false;
    }
}
