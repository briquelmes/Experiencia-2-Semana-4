package sistema_ventas_teatro_moro;

import java.util.Scanner;

/**
 *
 * @author Benjamin Riquelme
 */
public class Sistema_Ventas_Teatro_Moro {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("==== Bienvenido al Teatro Moro ====");

        int opcion = 0; // opción inicial distinta de 2 para que entre al ciclo
        
        // Menú principal utilizando un ciclo for (Alternativa 1)
        for (; opcion != 2;) {
            System.out.println("\n--- Menu Principal ---");
            System.out.println("1. Comprar entrada");
            System.out.println("2. Salir");
            System.out.print("Ingrese opcion: ");
            opcion = sc.nextInt();

            if (opcion == 1) {
                comprarEntrada(sc);
            } else if (opcion == 2) {
                System.out.println("Gracias por visitar el Teatro Moro. ¡Hasta pronto!");
            } else {
                System.out.println("Opcion invalida. Intente nuevamente.");
            }
        }
    }
    
    // Abstracción de control con métodos

    public static int calcularValorEntrada(int precioBaseEntrada, double descuento) {
        int valorEntrada = 0;
        valorEntrada = (int) (precioBaseEntrada - (precioBaseEntrada*descuento));
        return valorEntrada;
    }

    public static int ejecutarObtenerEdad(Scanner sc) {
        int edad;
        System.out.println("\nIngrese su edad:");
        edad = sc.nextInt();
        while(edad <= 0) {
            System.out.println("Edad invalida.");
            System.out.print("Ingrese su edad nuevamente:");
            edad = sc.nextInt();
        }
        return edad;
    }
    
    public static void comprarEntrada(Scanner sc) {
        int opcionVolverAComprar = 0;
        String ubicacionEntrada = "";
        int precioBaseEntrada = 0;
        int edad = 0;
        double descuento = 0.0;
        int valorEntrada = 0;
        do {
            int opcionZonaEntrada = ejecutarMenuZonaEntrada(sc); // obtener zona seleccionada para la entrada del usuario
            ubicacionEntrada = obtenerUbicacionEntrada(opcionZonaEntrada);
            precioBaseEntrada = obtenerPrecioBaseEntrada(sc,opcionZonaEntrada);  // obtener precio base en relacion a la zona escogida
            edad = ejecutarObtenerEdad(sc); // obtener edad del usuario
            descuento = obtenerDescuento(edad);
            valorEntrada = calcularValorEntrada(precioBaseEntrada,descuento);
            System.out.println("\nTotal a pagar: $" + valorEntrada);
            if(confirmarPago(sc, valorEntrada)) {
                System.out.println("Gracias por su compra, disfrute la función.");
            }
            
            opcionVolverAComprar = ejecutarVolverAComprar(sc); // Pregunta al usuario si quiere volver a realizar otra compra.
            
        } while(opcionVolverAComprar == 1); // terminar cuando el usuario no quiera seguir comprando entradas.   
        System.out.println("--- Resumen de la transaccion ---");
        System.out.println("Ubicacion del asiento: "+ubicacionEntrada);
        System.out.println("Precio Base: $"+precioBaseEntrada);
        System.out.println("Descuento aplicado: "+(int)(descuento*100)+"%");
        System.out.println("Precio final: $"+valorEntrada);
    }
    
    public static int ejecutarVolverAComprar(Scanner sc) {
        int opcion;
        System.out.println("\nDesea volver a comprar alguna entrada?");
        System.out.println("1. Si");
        System.out.println("2. No");
        opcion= sc.nextInt();
        while (opcion!= 1 && opcion != 2) {
            System.out.println("Opcion invalida.");
            System.out.print("Ingrese opcion nuevamente: ");
            opcion = sc.nextInt();
        }
        return opcion;
    }
    
    public static boolean confirmarPago(Scanner sc, int valorEntrada) {
        System.out.println("Pagar?");
        System.out.println("1. Si");
        System.out.println("2. No");
        int opcionPagar = sc.nextInt();
        while (opcionPagar != 1 && opcionPagar != 2) {
            System.out.println("Opcion invalida.");
            System.out.print("Ingrese opcion nuevamente: ");
            opcionPagar = sc.nextInt();
        }
        return opcionPagar == 1;
    }
    
    
    public static int ejecutarMenuZonaEntrada(Scanner sc) {
        int zonaEntrada;
        System.out.println("Seleccione ubicacion de su entrada:");
        System.out.println("1. Zona A - $35.000");
        System.out.println("2. Zona B - $20.000");
        System.out.println("3. Zona C - $9.000");
        System.out.print("Ingrese numero correspondiente: ");
        zonaEntrada = sc.nextInt();
        while (zonaEntrada < 1 || zonaEntrada > 3) {
            System.out.println("Ubicacion invalida.");
            System.out.print("Ingrese ubicacion nuevamente: ");
            zonaEntrada = sc.nextInt();
        }
        return zonaEntrada;
    }
    
    public static int obtenerPrecioBaseEntrada(Scanner sc, int zonaEntrada) {
        int precioBase = 0;
        if(zonaEntrada == 1) {
            precioBase = 35000;
        } else if(zonaEntrada == 2) {
            precioBase = 20000;
        } else if(zonaEntrada == 3) {
            precioBase = 9000;
        }
        return precioBase; 
    }

    private static String obtenerUbicacionEntrada(int opcionZonaEntrada) {
        String ubicacionEntrada = "";
        if(opcionZonaEntrada == 1) {
            ubicacionEntrada = "Zona A";
        } else if(opcionZonaEntrada == 2) {
            ubicacionEntrada = "Zona B";
        } else if(opcionZonaEntrada == 3) {
            ubicacionEntrada = "Zona C";
        }
        return ubicacionEntrada;
    }

    private static double obtenerDescuento(int edad) {
        double descuento = 0.0;
        if(edad >= 60) {
            descuento = 0.15;
        } else if(edad > 18 && edad < 25) {
            descuento = 0.10;
        }
        return descuento;
    }
    
}
