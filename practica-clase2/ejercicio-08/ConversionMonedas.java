// Programa que permite calcular el precio de un producto y mostrarlo en dólares y pesos colombianos

import java.util.Scanner;

public class ConversionMonedas {
    
    public static void main(String[] args) {

        /*
        GLOSARIO variables ↓
        - tasaCambio: Conversión de tasa de cambio de dólar a peso colombiano o viceversa.
        - resultadoPrecioConvertidoDC: Resultado con formula de conversión de tasa de cambio de dólar a pesos colombianos.
        - resultadoPrecioConvertidoCD: Resultado con formula de conversión de tasa de cambio de peso colombiano a dólar.
        */

        Scanner entrada = new Scanner(System.in);

        System.out.println("-- MENU --");
        System.out.println("1. Dólares a pesos colombianos");
        System.out.println("2. Pesos colombianos a dólares");
        System.out.print("Seleccione una opción de conversión (1-2): ");
        int opcion = entrada.nextInt();

        System.out.println("-----------------------------------------");


        // Declaracion de variables reutilizables
        double precioProducto = 0;
        double tasaCambio = 0;
        double resultadoPrecioConvertidoDC = 0;
        double resultadoPrecioConvertidoCD = 0;

        switch (opcion) {
            case 1:
                System.out.print("Ingrese el precio del producto (USD): ");
                precioProducto = entrada.nextDouble();

                System.out.print("Ingrese la tasa de cambio (pesos por 1 dólar): ");
                tasaCambio = entrada.nextDouble();

                if (precioProducto > 0 && tasaCambio > 0) {

                    // formulas conversiones (USD -> COP) Y (COP -> USD)
                    resultadoPrecioConvertidoDC = precioProducto * tasaCambio;
                    // resultadoPrecioConvertidoCD = resultadoPrecioConvertidoDC / tasaCambio; (OPCIONAL)
    
                    System.out.println();
                    System.out.println("RESULTADOS DE AMBAS CONVERSIONES:");
                    System.out.println("- Dólares a pesos colombianos (USD -> COP): $" + (int) resultadoPrecioConvertidoDC + " pesos colombianos.");
                    System.out.println("- Pesos colombianos a dólares (COP -> USD): $" + precioProducto + " dólares.");
                    
                }
                else {
                    System.out.println();
                    System.out.println("El precio y la tasa de cambio deben ser mayores a 0.");
                }

                break;
            case 2:

                System.out.print("Ingrese el precio del producto (COP): ");
                precioProducto = entrada.nextDouble();

                System.out.print("Ingrese la tasa de cambio (pesos por 1 dólar): ");
                tasaCambio = entrada.nextDouble();

                if (precioProducto > 0 && tasaCambio > 0) {

                    // formulas conversiones (COP -> USD) Y (USD -> COP)
                    resultadoPrecioConvertidoCD = precioProducto / tasaCambio;
                    // resultadoPrecioConvertidoDC = resultadoPrecioConvertidoCD * tasaCambio; (OPCIONAL)

                    System.out.println();
                    System.out.println("RESULTADOS DE AMBAS CONVERSIONES:");
                    System.out.println("- Pesos colombianos a dólares (COP -> USD): $" + resultadoPrecioConvertidoCD + " dólares.");
                    System.out.println("- Dólares a pesos colombianos (USD -> COP): $" + (int) precioProducto + " pesos colombianos.");

                }
                else {
                    System.out.println();
                    System.out.println("El precio y la tasa de cambio deben ser mayores a 0.");
                }

                break;
            default:
                System.out.println("Opción inválida.");
                break;
        }

        entrada.close();

    }

}
