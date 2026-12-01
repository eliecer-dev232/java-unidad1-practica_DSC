// Permite seleccionar desde un menú la categoría de un producto

import java.util.Scanner;

public class CategoriaProductos {

    public static void main(String[] args) {
        
        Scanner entrada = new Scanner(System.in);

        System.out.println("========= TECHSTORE =========");
        System.out.println();
        System.out.println("Seleccione una categoría:");
        System.out.println();
        System.out.println("1. Computadores");
        System.out.println("2. Periféricos");
        System.out.println("3. Accesorios");
        System.out.println("4. Componentes");
        System.out.println("5. Ver todas las categorías disponibles (plus)");
        System.out.println();
        System.out.print("Ingrese una opción: ");
        int opcion = entrada.nextInt();
        System.out.println();

        entrada.close();

        switch (opcion) {
            case 1:
                System.out.println("Categoría seleccionada: Computadores");
                System.out.println("Productos disponibles: PC escritorio, Laptop y Mini PC.");
                break;
            case 2:
                System.out.println("Categoría seleccionada: Periféricos");
                System.out.println("Productos disponibles: Teclados, mouse y monitores.");
                break;
            case 3:
                System.out.println("Categoría seleccionada: Accesorios");
                System.out.println("Productos disponibles: Audífonos, Adaptadores USB Hub y Parlantes.");
                break;
            case 4:
                System.out.println("Categoría seleccionada: Componentes");
                System.out.println("Productos disponibles: Tarjetas Gráficas, Procesadores y Memorias RAM.");
                break;
            case 5:
                System.out.println("Categorías disponibles:");
                System.out.println("1. Computadores");
                System.out.println("2. Periféricos");
                System.out.println("3. Accesorios");
                System.out.println("4. Componentes");
                break;
            default:
                System.out.println("Opción inválida");
                break;
        }

    }

}