
package com.mycompany.contructoresejercicios;

import java.util.Scanner;


public class datos {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("nombre");
        String nom = sc.next();
        
        System.out.println("edad");
        int edad = sc.nextInt();
        
        System.out.println("programa formacion");
        String ProgForma = sc.next();
        
        ContructoresEjercicios resp = new ContructoresEjercicios(nom, edad, ProgForma);
        System.out.println("");
        
        resp.mostrarInfo();
        resp.esMayorDeEdad(edad);
        
        System.out.println("Es mayor de edad? " + resp.esMayorDeEdad(edad));
        
    }
    
}

    
    
    
    

