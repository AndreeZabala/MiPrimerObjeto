package org.andreezabala.model;

public class Perro {

     //atributos de clase: nombre y color

    private String nombre;

    private String color;

    //constructor

    public Perro(String nombre, String color){

        this.nombre = nombre;

        this.color = color;

    }

    public Perro(){}

    //métodos o acciones del objeto

    public void ladrar(){

        System.out.println("Guau, guau!");

    }

    //Getters y Setters

    public String getNombre(){

        return this.nombre;

    }

    public void setNombre(String nombre){

        //contraseña

        //verificador de sintaxis

        this.nombre = nombre;

    }
 
    public String getColor() {

        return color;

    }
 
    public void setColor(String color) {

        this.color = color;

    }


}

 