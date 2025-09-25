package clasesproducto;

import java.util.Scanner;

public class ClasesProductos2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("ingrese el nombre del producto");
        String nom = sc.nextLine();
        System.out.println("ingre el precio del producto");
        double precio = sc.nextDouble();
        System.out.println("ingrese el stock del producto");
        int stock = sc.nextInt();

        ClasesProducto resp = new ClasesProducto(nom, precio, stock);
        System.out.println("valor  total intervalo " + resp.calcularValorInventario());

    }
}
