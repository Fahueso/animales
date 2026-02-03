package com.iescamp.models;

public class Date {
    public int publico;
    protected int protegido;
    int defecto;
    private int privado;


    public int getPublico() {
        return publico;
    }

    public void setPublico(int publico) {
        this.publico = publico;
    }

    public int getProtegido() {
        return protegido;
    }

    public void setProtegido(int protegido) {
        this.protegido = protegido;
    }

    public int getDefecto() {
        return defecto;
    }

    public void setDefecto(int defecto) {
        this.defecto = defecto;
    }

    public int getPrivado() {
        return privado;
    }

    public void setPrivado(int privado) {
        this.privado = privado;
    }
}
