// Permite comprar productos siempre y cuando exista inventario disponible

import java.util.Scanner;

public class ValidacionInventario {
    
    public static void main(String[] args) {
        
        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese el nombre del producto: ");
        String nombreProducto = entrada.nextLine();

        System.out.print("Ingrese la cantidad disponible en inventario: ");
        int cantidadDisponible = entrada.nextInt();

        System.out.print("Ingrese la cantidad que desea comprar: ");
        int cantidadComprar = entrada.nextInt();

        entrada.close();

        if (cantidadComprar <= cantidadDisponible) {

            System.out.println();
            System.out.println("Producto: " + nombreProducto);
            System.out.println("Inventario disponible: " + cantidadDisponible);
            System.out.println("Cantidad solicitada: " + cantidadComprar);
            System.out.println();
            System.out.println("Resultado: Compra disponible.");
            // Calculo unidades disponibles en inventario luego de una compra.
            int cantidadStock = (cantidadDisponible - cantidadComprar);
            System.out.println("queda(n) : [" + cantidadStock + "] unidad(es) en stock.");

        } else {

            System.out.println();
            System.out.println("Producto: " + nombreProducto);
            System.out.println("Inventario disponible: " + cantidadDisponible);
            System.out.println("Cantidad solicitada: " + cantidadComprar);
            System.out.println();
            System.out.println("Resultado: Inventario insuficiente.");

        }

    }

}
