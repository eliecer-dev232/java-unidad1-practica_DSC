// Programa permite mediante métodos validar que una compra sea válida o no

import java.util.Scanner;

public class ValidadorCompra {

    public static boolean validarCompra(int cantidadDisponible, int cantidadSolicitada) {

        return cantidadSolicitada > 0 && cantidadSolicitada <= cantidadDisponible;

    }

    public static void main(String[] args) {

        // Declaración e inicialización de la clase Scanner
        Scanner entrada = new Scanner(System.in);

        // Declaración de variables y solicitud de datos al usuario (Scanner)
        System.out.print("Precio unitario: $");
        double precioUnitario = entrada.nextDouble();

        System.out.print("Cantidad de unidades: ");
        int cantidad = entrada.nextInt();
        
        entrada.close();
        
        int contador = 0;
        double valorAcumulado = 0;
        double totalPagar = 0;

        // Variable establecida con valor límite
        int cantidadDisponible = 20;
        
        // LLamando y guardando la respuesta del método en una variable que se usa más adelante
        boolean compraValida = validarCompra(cantidadDisponible, cantidad);

        if (!compraValida == false) {

            System.out.println();
            System.out.println("¿La compra es válida? " + compraValida);
            System.out.println();
            System.out.println("Cantidad inválida.");

        } else {

            System.out.println();
            System.out.println("¿La compra es válida? " + compraValida);
            System.out.println();
            System.out.println("Procesando compra...");
            System.out.println();

            while (contador < cantidad) {
                contador++;
                System.out.println("Unidad " + contador + ": $" + precioUnitario);
                valorAcumulado += precioUnitario; // Equivalente(+=): valorAcumulado = valorAcumulado + precioUnitario;
            }

            System.out.println();

            System.out.println("Total de unidades: " + cantidad);

            System.out.println("Valor acumulado: $" + valorAcumulado);

            totalPagar = valorAcumulado;
            System.out.println("Total a pagar: $" + totalPagar);

        }
    }
}
