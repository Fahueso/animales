package com.iescamp.models;

public class Perro extends Canido{
    private String raza;

    public Perro(String nombre, String sexo, String pelo, int colmillos, String raza) {
        super(nombre, sexo, pelo, colmillos);
        this.raza = raza;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    @Override
    public String toString() {
        return "Perro{" +
                super.toString() +
                "raza='" + raza + '\'' +
                '}';
    }

    //como esta clase no es abstract es obligatorio implementarla!!
    //viene desde SerVivo
    @Override
    public void alimentarse() {
        System.out.println("Asi comen los perros");
    }

    //como esta clase no es abstract es obligatorio implementarla!!
    //viene desde CAnido
    @Override
    public void aullar() {
        System.out.println("Aullido de perro");
    }

    public void darMano(){
        System.out.println("Te doy la mano");
    }


}
