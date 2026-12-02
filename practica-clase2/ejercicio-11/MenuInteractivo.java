// Menú interactivo que permanece disponible solo hasta que el usuario decida salirse

import java.util.Scanner;

public class MenuInteractivo {
    
    public static void main(String[] args) {
        
        // Declaración e inicialización de la clase Scanner
        Scanner entrada = new Scanner(System.in);

        // Declaración de variable
        int opcion = 0;

        do {
            
            System.out.println();
            System.out.println("================================");
            System.out.println("       SISTEMA TECHSTORE        ");
            System.out.println("================================");
            System.out.println();
            System.out.println("1. Consultar productos.");
            System.out.println("2. Registrar una compra.");
            System.out.println("3. Consultar promociones.");
            System.out.println("4. Consultar información de la tienda.");
            System.out.println("5. Salir.");
            System.out.println();
            System.out.print("Seleccione una opción: ");
            opcion = entrada.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("<<CONSULTAR PRODUCTOS>>");
                    break;
                case 2:
                    System.out.println("<<REGISTRAR COMPRA>>");
                    break;
                case 3:
                    System.out.println("<<CONSULTAR PROMOCIONES>>");
                    break;
                case 4:
                    System.out.println("<<CONSULTAR INFORMACION TIENDA>>");
                    break;
                case 5:
                    System.out.println();
                    System.out.println("Nos vemos, ¡gracias por su visita!.");
                    break;
                default:
                    System.out.println("Ingrese una opción válida (1-5).");
                    break;
            }
            
        } while (opcion != 5);

        entrada.close();
    }

}
