// Este programa permite calcular el descuento y el total de una compra reutilizando operaciones en métodos con parámetros y  valores de retorno
public class CalcularDescuentoTotal {
    
    public static double calcularDescuento(double valorCompra, double porcentajeDescuento) {
        return (valorCompra * porcentajeDescuento) / 100;
    }

    public static double calcularTotal(double subtotal, double descuento) {
        return (subtotal - descuento);
    }

    public static void main(String[] args) {

        double valorCompra = 200000;
        double porcentajeDescuento = 10;
        double descuento = calcularDescuento(valorCompra, porcentajeDescuento);
        double totalCompra = calcularTotal(valorCompra, descuento);

        System.out.println("Valor de la compra: $" + valorCompra);
        System.out.println("Descuento aplicado: $" + descuento);
        System.out.println("-------------------------------");
        System.out.println("TOTAL COMPRA: $" + totalCompra);

    }
}
