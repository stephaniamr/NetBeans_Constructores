package com.mycompany.clasempleado;

import java.util.Scanner;

public class DatosEmple {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese el nombre: ");
        String nom = sc.next();

        System.out.println("Ingrese el salario: ");
        Double salario = sc.nextDouble();

        System.out.println("Ingrese el cargo");
        String cargo = sc.next();

        ClasEmpleado resp = new ClasEmpleado(nom, salario, cargo);
        System.out.println("");

        resp.mostrarDatos();

        System.out.println("Ingrese el porcentaje del aumento");
        Double porcentaje = sc.nextDouble();

        resp.aumentarSalario(porcentaje);

        System.out.println("\nDespues del aumento");
        resp.mostrarDatos();

    }

}
