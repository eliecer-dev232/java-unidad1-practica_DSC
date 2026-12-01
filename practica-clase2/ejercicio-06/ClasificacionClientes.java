// Permite clasificar a los clientes dependiendo de su tipo y cuanto sea el valor de su compra

import java.util.Scanner;

public class ClasificacionClientes {

    public static void main(String[] args) {

        // Valores constantes establecidos que NO cambian
        final double PORCENTAJE_DESCUENTO_15 = 15;
        final double PORCENTAJE_DESCUENTO_10 = 10;
        final double PORCENTAJE_DESCUENTO_5 = 5;
        final double PORCENTAJE_SIN_DESCUENTO = 0;
        final double LIMITE_COMPRA = 500000;

        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese el nombre del cliente: ");
        String nombreCliente = entrada.nextLine();

        System.out.print("Ingrese el valor de su compra: ");
        double valorCompra = entrada.nextDouble();

        System.out.print("Ingrese si esta registrado como cliente frecuente: ");
        boolean clienteFrecuente = entrada.nextBoolean();

        entrada.close();

        if (valorCompra <= 0 ) {

            System.out.println("Valor inválido.");

        } else {

            if (clienteFrecuente && valorCompra > LIMITE_COMPRA) {

                double descuento = (valorCompra * PORCENTAJE_DESCUENTO_15) / 100;
                double totalPagar = (valorCompra - descuento);
                System.out.println();
                System.out.println("<< Cliente: " + nombreCliente + " >>");
                System.out.println("Descuento(" + PORCENTAJE_DESCUENTO_15 + "%): $" + descuento);
                System.out.println("Total a pagar: $" + totalPagar);

            }
            else if (clienteFrecuente && valorCompra <= LIMITE_COMPRA) {
                
                double descuento = (valorCompra * PORCENTAJE_DESCUENTO_10) / 100;
                double totalPagar = (valorCompra - descuento);
                System.out.println();
                System.out.println("<< Cliente: " + nombreCliente + " >>");
                System.out.println("Descuento(" + PORCENTAJE_DESCUENTO_10 + "%): $" + descuento);
                System.out.println("Total a pagar: $" + totalPagar);

            }
            else if (!clienteFrecuente && valorCompra > LIMITE_COMPRA) {

                double descuento = (valorCompra * PORCENTAJE_DESCUENTO_5) / 100;
                double totalPagar = (valorCompra - descuento);
                System.out.println();
                System.out.println("<< Cliente: " + nombreCliente + " >>");
                System.out.println("Descuento(" + PORCENTAJE_DESCUENTO_5 + "%): $" + descuento);
                System.out.println("Total a pagar: $" + totalPagar);

            }
            else {
                
                double descuento = (valorCompra * PORCENTAJE_SIN_DESCUENTO) / 100;
                double totalPagar = (valorCompra - descuento);
                System.out.println();
                System.out.println("<< Cliente: " + nombreCliente + " >>");
                System.out.println("Descuento(" + PORCENTAJE_SIN_DESCUENTO + "%): $" + descuento);
                System.out.println("Total a pagar: $" + totalPagar);

            }

        }

    }

}