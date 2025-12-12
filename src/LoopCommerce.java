import java.util.Scanner;

public class LoopCommerce {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Productos (String[]) y precios (int[]) en paralelo (mismo índice)
        String[] productos = {
                "Leche",
                "Arroz",
                "Yogur",
                "Huevos",
                "Pan integral"
        };

        int[] precios = {1500, 1200, 900, 2200, 1700};

        int opcion;
        int subtotal = 0;

        // Menú principal (do-while)
        do {
            System.out.println("\nLOOPCOMMERCE");
            System.out.println("1) Ver productos disponibles");
            System.out.println("2) Agregar productos al carrito");
            System.out.println("3) Ver subtotal actual");
            System.out.println("4) Realizar checkout");
            System.out.println("5) Salir");
            System.out.print("Elige una opción: ");

            // Validación simple (if/else) para evitar que se caiga si no es número
            if (sc.hasNextInt()) {
                opcion = sc.nextInt();
            } else {
                System.out.println("❌ Debes ingresar un número.");
                sc.next(); // limpiar entrada no numérica
                opcion = -1;
            }

            if (opcion == 1) {
                // Listar productos (foreach) -> como foreach no entrega índice,
                // usamos un contador manual.
                System.out.println("\nProductos disponibles");
                int i = 1;
                for (String p : productos) {
                    System.out.println(i + ") " + p + " - $" + precios[i - 1]);
                    i++;
                }

            } else if (opcion == 2) {
                // Agregar productos al carrito (while)
                System.out.println("\n Agregar al carrito");
                System.out.println("Ingresa el número del producto para agregarlo.");
                System.out.println("Ingresa 0 para volver al menú.");

                int seleccion = -1;
                while (seleccion != 0) {
                    System.out.print("Producto (0 para salir): ");

                    if (sc.hasNextInt()) {
                        seleccion = sc.nextInt();
                    } else {
                        System.out.println(" Ingresa un número válido ❌.");
                        sc.next();
                        continue; // volver al inicio del while
                    }

                    // if/else + operadores lógicos
                    if (seleccion == 0) {
                        System.out.println("Volviendo al menú...");
                    } else if (seleccion >= 1 && seleccion <= productos.length) {
                        int index = seleccion - 1;
                        subtotal += precios[index]; // acumulador + operador aritmético
                        System.out.println("✅ Agregado: " + productos[index] + " ($" + precios[index] + ")");
                        System.out.println("Subtotal actual: $" + subtotal);
                    } else {
                        System.out.println(" Opción inválida ❌ Debe ser entre 1 y " + productos.length + " o 0.");
                    }
                }

            } else if (opcion == 3) {
                // Ver subtotal
                System.out.println("\n Subtotal actual");
                System.out.println("Subtotal: $" + subtotal);

            } else if (opcion == 4) {
                // Checkout (for) con 4 pasos fijos
                if (subtotal <= 0) {
                    System.out.println("\n No puedes hacer checkout: el carrito está vacío ❌.");
                } else {
                    System.out.println("\nCHECKOUT");
                    System.out.println("Total a pagar: $" + subtotal);

                    for (int paso = 1; paso <= 4; paso++) {
                        if (paso == 1) {
                            System.out.println("1) Validación de stock...");
                        } else if (paso == 2) {
                            System.out.println("2) Confirmación de datos...");
                        } else if (paso == 3) {
                            System.out.println("3) Procesamiento de pago...");
                        } else {
                            System.out.println("4) Generación de envío...");
                        }
                    }

                    System.out.println("✅ Compra finalizada. Gracias por tu compra");
                    subtotal = 0; // reiniciar carrito
                }

            } else if (opcion == 5) {
                System.out.println("\n Saliendo del sistema 👋...");

            } else {
                System.out.println("\n❌ Opción inválida. Intenta de nuevo.");
            }

        } while (opcion != 5);

        sc.close();
    }
}
