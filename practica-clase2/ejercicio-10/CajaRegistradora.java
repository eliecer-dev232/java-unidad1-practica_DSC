// Permite simular el comportamiento de una caja registradora acumulando el valor de todas las unidades compradas

import java.util.Scanner;

public class CajaRegistradora {
    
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

        if (cantidad <= 0) {

            System.out.println();
            System.out.println("Cantidad inválida.");

        } else {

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
