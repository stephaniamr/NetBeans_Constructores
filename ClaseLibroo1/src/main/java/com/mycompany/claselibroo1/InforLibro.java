package com.mycompany.claselibroo1;

import java.util.Scanner;

public class InforLibro {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Ingrese el titulo: ");
        String titulo = sc.next();
        
        System.out.println("Ingrese el autor: ");
        String autor = sc.next();
        
        System.out.println("Ingrese el numero de paginas");
        int nroPaginas = sc.nextInt();
        
        ClaseLibroo1 resp = new ClaseLibroo1(titulo, autor, nroPaginas);
        System.out.println("");
        
        resp.mostrarResumen();
        resp.esLargo(nroPaginas);
        
        System.out.println("El numero de paginas es mayor a 300? " + resp.esLargo(nroPaginas));
        
    }
    
}


