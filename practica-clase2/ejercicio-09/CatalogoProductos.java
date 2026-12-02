// Permite imprimir los 10 numeros de productos generados y además imprimir aparte los numeros pares entre 10 numeros.

public class CatalogoProductos {
    
    public static void main(String[] args) {
        
        System.out.println("========== CATÁLOGO TECHSTORE ==========");
        System.out.println();

        // Impresión de 10 numeros de productos
        for(int i = 1; i <= 10; i++) {
            System.out.println("Producto número: " + i);
        }

        System.out.println();
        System.out.println("- RETO (Numeros pares):");
        System.out.println();

        // Impresión de 10 numeros de productos pares
        for(int i = 1; i <= 10; i++) {
            if (i % 2 == 0) {
                
                System.out.println("Producto número: " + i);
                
            }
        }

    }

}
