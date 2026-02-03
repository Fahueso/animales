package com.iescamp.models;

public abstract class Animal extends SerVivo{
    private String sexo;

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public Animal(String nombre, String sexo) {
        this.setNombre(nombre);
        this.sexo = sexo;
    }

    @Override
    public String toString() {
        return "Animal{" +
                super.toString() +
                "sexo='" + sexo + '\'' +
                '}';
    }
}
