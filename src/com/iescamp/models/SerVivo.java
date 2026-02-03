package com.iescamp.models;

public abstract class SerVivo {
    private String nombre;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public SerVivo(String nombre) {
        this.nombre = nombre;
    }

    public SerVivo() {
    }

    @Override
    public String toString() {
        return "SerVivo{" +
                "nombre='" + nombre + '\'' +
                '}';
    }

    //este método se implementara obligatoriamente en las subclases
    //que no sean abstract
    public abstract void alimentarse();
}
