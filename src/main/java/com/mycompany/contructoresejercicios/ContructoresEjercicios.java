package com.mycompany.contructoresejercicios;

import java.util.Scanner;

public class ContructoresEjercicios {

    private String nom;
    private int edad;
    private String ProgForma;

    public ContructoresEjercicios(String nom, int edad, String ProgForma) {
        this.nom = nom;
        this.edad = edad;
        this.ProgForma = ProgForma;
    }

//GETTER Y SETTER
    //recube y modifica el dato de ese campo
    public void setnom(String nom) {
        this.nom = nom;
    }

    public void setedad(int edad) {
        this.edad = edad;
    }

    public void setest(double est) {
        this.ProgForma = ProgForma;

    }

    //retornar datos
    public String getnom() {
        return nom;
    }

    public int getedad() {
        return edad;
    }

    public String getProgForma() {
        return ProgForma;
    }

    public void mostrarInfo() {
        System.out.println("El nombre es: " + nom);
        System.out.println("La edad es: " + edad);
        System.out.println("El programa de formacion es: " + ProgForma);
    }

    public boolean esMayorDeEdad(int edad) {
        return edad >= 18;

    }

    public static void main(String[] args) {

    }

}
