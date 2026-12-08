// Programa que permite calcular el precio de una compra sacando el subtotal de esta reutilizando métodos
public class CalcularSubtotal {
    
    public static void calcularSubtotal(double precio, int cantidad) { // parámetros
        double subtotal = precio * cantidad;
        System.out.println("Subtotal de la compra: $" + subtotal);
    }

    public static void main(String[] args) {
        calcularSubtotal(50000, 3); // argumentos
    }

}
