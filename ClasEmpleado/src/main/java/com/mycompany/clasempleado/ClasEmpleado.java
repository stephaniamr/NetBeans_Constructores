package com.mycompany.clasempleado;

public class ClasEmpleado {

    private String nom;
    private Double salario;
    private String cargo;

    public ClasEmpleado(String nom, Double salario, String cargo) {
        this.nom = nom;
        this.salario = salario;
        this.cargo = cargo;
    }

    public void setnom() {
        this.nom = nom;
    }
    public void setsalario() {
        this.salario = salario;
    }
    public void setcargo() {
        this.cargo = cargo;
    }
    public String getnom() {
        return nom;
    }
    public Double getsalario() {
        return salario;
    }
    public String getcargo() {
        return cargo;
    }
    public void aumentarSalario(double porcentaje) {
        if (porcentaje > 0) {
            salario += salario * (porcentaje / 100);
        }
    }
    public void mostrarDatos() {
        System.out.println("El nombre es: " + nom);
        System.out.println("El salario es: " + salario);
        System.out.println("El cargo es: " + cargo);

    }

    public static void main(String[] args) {

    }
}





