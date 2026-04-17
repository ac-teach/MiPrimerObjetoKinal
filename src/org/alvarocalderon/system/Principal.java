package org.alvarocalderon.system;

import org.alvarocalderon.model.Gato;
import org.alvarocalderon.model.Perro;


public class Principal {
    public static void main(String[] args) {
        //System.out.println("Hola Mundo!, este es mi primer objeto (aun no esta)");
        //instancia del clase Perro: new
        Perro tommy = new Perro();
        Perro perro2 = new Perro();
        Perro perro3 = new Perro();
        //tommy.nombre = "Patricius";
        System.out.println("Nombre: "+tommy.getNombre()+".");
        tommy.setNombre("Tommy");
        System.out.println("Nombre despues del set: " + tommy.getNombre());
        
        System.out.println("Color: "+ tommy.getColor()+".");
        tommy.setColor("Verde");
        System.out.println("Color después del set: "+ tommy.getColor());
        
        perro2.setNombre("Chuleta");
        perro2.setColor("Negro con blanco");
        
        perro3.setNombre("Titan");
        perro3.setColor("Negro");
        
//        
//        Gato gato1 = new Gato("Misifus", "Negro");
//        tommy.ladrar();
//        gato1.Mauyar();
//        System.out.println("Esta vivooooooooo!");
        
        
       
        
    }
}
