/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.andreezabala.system;

import org.andreezabala.model.Perro;
import org.andreezabala.model.Gato;
        
/**
 *
 * @author informatica
 */
public class Principal {
    public static void main(String[] args) {
        System.out.println("Hola Mundo!, este es mi primer primer objeto (aun no esta)");
        //instacia del clase perro new
        Perro tommy = new Perro();
        Perro perro2 = new Perro();
        //tommy.nombre = "Patricio";
        System.out.println("Nombre: "+tommy.getNombre ()+".");
        tommy.setNombre("Tommy");
        System.out.println("Nombre despues del set: " + tommy.getNombre());
        
        System.out.println("Color: "+ tommy.getColor()+".");
        tommy.setColor("Verde");
        System.out.println("Color despues del set:"+ tommy.getColor());
        
        perro2.setNombre("Chuleta");
        perro2.setColor("Negro con blanco");
        //Gato chabala = new Gato("chabala", "Cafe");
        //tommy.ladrar();
        //chabala.Ronroñar();
        //System.out.println("Estan vivoooooooos!");
    }
}
