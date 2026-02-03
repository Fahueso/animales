package com.iescamp.models;

public abstract class Mamifero extends Animal{
    private String pelo;

    public String getPelo() {
        return pelo;
    }

    public void setPelo(String pelo) {
        this.pelo = pelo;
    }

    public Mamifero(String nombre, String sexo, String pelo) {
        super(nombre, sexo);
        this.pelo = pelo;
    }

    @Override
    public String toString() {
        return "Mamifero{" +
                super.toString() +
                "pelo='" + pelo + '\'' +
                '}';
    }

    public boolean isViviparo(){
        return true;
    }
}
