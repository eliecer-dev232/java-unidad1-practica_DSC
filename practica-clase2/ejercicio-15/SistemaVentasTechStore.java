import java.util.Scanner;

public class SistemaVentasTechStore {

    // Métodos reutilizables hacia 'main'
    public static void mostrarMenu() {
        String textoMenu = """
                ================================
                        TECHSTORE
                ================================

                1. Consultar información.
                2. Realizar una compra.
                3. Salir.

                Seleccione una opción:\s""";
        System.out.print(textoMenu);
    }

    public static String mostrarInformación(String nombreTienda, double porcentajeIva) { 
        return """
                ====================================================
                       BIENVENIDO A %s               
                ====================================================
                IVA aplicable: %.1f%%

                Servicios ofrecidos:
                - Venta de computadores, notebooks y componentes.
                - Periféricos y accesorios tecnológicos.
                - Asesoría técnica y armado de equipos a medida.
                - Garantía legal y soporte postventa en tienda.
                ====================================================
                """.formatted(nombreTienda, porcentajeIva);
    }

    public static boolean validarCompra(int cantidadDisponible, int cantidadSolicitada) {
        return cantidadSolicitada > 0 && cantidadSolicitada <= cantidadDisponible;
    }

    public static double calcularSubtotal(int precioEntero, int cantidad) {
        double subTotal = precioEntero * cantidad;
        return subTotal;
    }

    public static double calcularDescuento(double subTotal, double porcentajeDescuento) {
        return (subTotal * porcentajeDescuento / 100);
    }

    public static double calcularIva(double baseGravable, double porcentajeIva) {
        return (baseGravable * porcentajeIva / 100);
    }

    public static double calcularTotal(double baseGravable, double iva) {
        return (baseGravable + iva);
    }

    public static void mostrarComprobante(String nombreCliente, String nombreProducto, int precioEntero, int cantidad, int subTotal, int descuento, int baseGravable, int porcentajeIva ,int iva, int total) {
        for(int i = 1; i <= 40; i++) {
            System.out.print("=");
        }
        System.out.println();
        System.out.println("""
                \t\s\s\sTECHSTORE
                \t\s\sCOMPROBANTE""");
        for(int i = 1; i <= 40; i++) {
            System.out.print("=");
        }
        System.out.println();
        System.out.println();
        System.out.println("Cliente: " + nombreCliente);
        System.out.println("Producto: " + nombreProducto);
        System.out.println("Precio unitario: $" + precioEntero);
        System.out.println("Cantidad: " + cantidad);
        System.out.println();
        for(int i = 1; i <= 40; i++) {
            System.out.print("-");
        }
        System.out.println();
        System.out.println("Subtotal:                 $" + subTotal);
        System.out.println("Descuento:                $" + descuento);
        System.out.println("Base gravable:            $" + baseGravable);
        System.out.println("IVA ("+ porcentajeIva +" %):               $" + iva);
        for(int i = 1; i <= 40; i++) {
            System.out.print("-");
        }
        System.out.println();
        System.out.println("TOTAL A PAGAR:            $" + total);
        for(int i = 1; i <= 40; i++) {
            System.out.print("=");
        }
        System.out.println();
        System.out.println();
        System.out.println("¡Gracias por comprar en TechStore!");
    }

    // Método 'main' principal
    public static void main(String[] args) {

        final String NOMBRE_TIENDA = "TECHSTORE";
        final double PORCENTAJE_IVA = 19; // 19%
        final double PORCENTAJE_DESCUENTO = 10;  // 10%

        Scanner entrada = new Scanner(System.in);

        int opcion = 0;

        do {
            mostrarMenu();
            opcion = entrada.nextInt();
            entrada.nextLine();

            switch (opcion) {
                case 1:
                    System.out.println();
                    String mostrarInfoTienda = mostrarInformación(NOMBRE_TIENDA, PORCENTAJE_IVA);
                    System.out.println(mostrarInfoTienda);
                    break;
                case 2:
                    System.out.println();

                    System.out.print("Ingrese el nombre del cliente: ");
                    String nombreCliente = entrada.nextLine();

                    System.out.print("Ingrese el nombre del producto: ");
                    String nombreProducto = entrada.nextLine();

                    System.out.print("Ingrese el precio del producto: $");
                    double precio = entrada.nextDouble();

                    // Conversión del precio double -> int
                    int precioEntero = (int) precio;

                    System.out.print("Ingrese la cantidad de productos a comprar: ");
                    int cantidadSolicitada = entrada.nextInt();

                    System.out.print("Ingrese la cantidad de productos en inventario: ");
                    int cantidadDisponible = entrada.nextInt();

                    System.out.print("¿Es cliente frecuente? (true/false): ");
                    boolean clienteFrecuente = entrada.nextBoolean();

                    boolean compraValida = validarCompra(cantidadDisponible, cantidadSolicitada);

                    if (precioEntero > 0 && compraValida == true) {
                        System.out.println();
                        System.out.println("¿La compra es válida? " + compraValida);
                        System.out.println();
                        System.out.println("Procesando compra...");
                        System.out.println();

                        int contador = 0;
                        int valorAcumulado = 0;

                        while (contador < cantidadSolicitada) {
                            contador++;
                            System.out.println("Unidad " + contador + ": $" + precioEntero);
                            valorAcumulado += precioEntero; // Equivalente(+=): valorAcumulado = valorAcumulado + precioEntero;
                        }
            
                        System.out.println();
            
                        System.out.println("Total de unidades: " + cantidadSolicitada);
            
                        System.out.println("Valor acumulado: $" + valorAcumulado);

                        System.out.println();

                        // Calcular subtotal
                        int subTotal = (int) calcularSubtotal(precioEntero, cantidadSolicitada);

                        // Calcular descuento, cuando corresponda y mostrar comprobante
                        if (clienteFrecuente) {

                            int descuento = (int) calcularDescuento(subTotal, PORCENTAJE_DESCUENTO);
                            int baseGravable = subTotal - descuento;

                            // Calcular IVA
                            int iva = (int) calcularIva(baseGravable, PORCENTAJE_IVA);

                            // Calcular TOTAL
                            int total = (int) calcularTotal(baseGravable, iva);

                            // Mostrar el comprobante
                            mostrarComprobante(nombreCliente, nombreProducto, precioEntero, cantidadSolicitada, subTotal, descuento, baseGravable, (int)PORCENTAJE_IVA, iva, total);

                        } else {

                            int descuento = 0;
                            int baseGravable = subTotal - descuento;
    
                            // Calcular IVA
                            int iva = (int) calcularIva(baseGravable, PORCENTAJE_IVA);
    
                            // Calcular TOTAL
                            int total = (int) calcularTotal(baseGravable, iva);
    
                            // Mostrar el comprobante
                            mostrarComprobante(nombreCliente, nombreProducto, precioEntero, cantidadSolicitada, subTotal, descuento, baseGravable, (int)PORCENTAJE_IVA, iva, total);

                        }


                    } else if(precioEntero <= 0) {
                        System.out.println();
                        System.out.println("Precio inválido (mayor o igual a 0).");
                        System.out.println("Compra no procesada...");
                        System.out.println();
                    } else if(cantidadSolicitada <= 0) {
                        System.out.println();
                        System.out.println("La cantidad solicitada es inválida (mayor a igual a 0).");
                        System.out.println("Compra no procesada...");
                        System.out.println();
                    } else if(cantidadSolicitada > cantidadDisponible){
                        System.out.println();
                        System.out.println("La cantidad solicitada es inválida (esta es mayor a la cantidad disponible en stock).");
                        System.out.println("Compra no procesada...");
                        System.out.println();
                    } else {
                        System.out.println();
                        System.out.println("Compra no procesada...");
                        System.out.println();
                    }

                    System.out.println();
                    break;
                case 3:
                    System.out.println();
                    System.out.println("Muchas gracias por comprar en TECHSTORE, ¡hasta pronto!.");
                    break;
                default:
                    System.out.println();
                    System.out.println("Ingrese una opción válida (1-3).");
                    System.out.println();
                    break;
            }

        } while(opcion != 3);

        entrada.close();
        
    }

}
