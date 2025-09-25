package clasesproducto;

import java.util.Scanner;

public class ClasesProducto {

    private String nom;
    private double precio;
    private int stock;

    public ClasesProducto(String nom, double precio, int stock) {
        this.nom = nom;
        this.precio = precio;
        this.stock = stock;
    }

    public void setnom(String nom) {
        this.nom = nom;
    }

    public void setprecio(double precio) {
        this.precio = precio;
    }

    public void setstock(int stock) {
        this.stock = stock;
    }

    //retornar datos
    public String getnom() {
        return nom;
    }

    public double getprecio() {
        return precio;

    }

    public int getstock() {
        return stock;
    }

    //metodo extra
    public double calcularValorInventario() {
        return precio * stock;

    }

    public void vender(int cantidad) {
        if (cantidad <= stock) {
            stock -= cantidad;
           System.out.println("se vendieron"+cantidad+" unidades"); 
}else{
            System.out.println("no hay suficiente stock"+cantidad+"unidades");
        }
    }

    public static void main(String[] args) {
        
       
    }

}
