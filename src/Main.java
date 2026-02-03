import com.iescamp.models.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;


public class Main{
    public static void main(String args[]){

       Perro perro1 = new Perro("Rufus","Macho", "Verde", 4, "Pekines");
       Perro perro2 = new Perro("Otro","Hembra", "Azul", 4, "Pekines");
       Lobo lobo1 = new Lobo("Otro","Hembra", "Azul", 4);


     //   System.out.println(perro1.isViviparo());//true
        Ornitorrinco ornitorrinco = new Ornitorrinco("Perry","Macho","Marron");
      //  System.out.println(ornitorrinco.isViviparo());//false

        ArrayList<Mamifero> mamiferos = new ArrayList<>();
        mamiferos.add(perro1);
        mamiferos.add(perro2);
        mamiferos.add(ornitorrinco);
        mamiferos.add(lobo1);


        for(Mamifero mamifero:mamiferos){
            System.out.println(mamifero.isViviparo());
            if (mamifero instanceof Canido){
                Canido canido = (Canido) mamifero;
                canido.aullar();
            }
            if (mamifero instanceof  Perro){
                Perro perro = (Perro) mamifero;
                perro.darMano();
            }
        }






    }
}