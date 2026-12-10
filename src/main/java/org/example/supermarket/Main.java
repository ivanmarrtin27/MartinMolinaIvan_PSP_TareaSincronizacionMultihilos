package org.example.supermarket;

import org.iesalandalus.programacion.utilidades.Entrada;

/**
 * Lee M (clientes) y N (cajas) por args o por teclado y abre el supermercado.
 */
public class Main {

    public static void main(String[] args) {
        int numeroClientes;
        int numeroCajas;

        if (args.length >= 2) {
            // M y N vienen por línea de comandos
            try {
                numeroClientes = Integer.parseInt(args[0]);
                numeroCajas = Integer.parseInt(args[1]);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("ERROR: M y N deben ser números enteros.");
            }
            if (numeroClientes < 1) {
                throw new IllegalArgumentException("ERROR: El número de clientes debe ser mayor que 0.");
            }
            if (numeroCajas < 1) {
                throw new IllegalArgumentException("ERROR: El número de cajas debe ser mayor que 0.");
            }
        } else if (args.length > 0) {
            throw new IllegalArgumentException("ERROR: Se deben indicar M (clientes) y N (cajas).");
        } else {
            // si no hay args, se piden por teclado
            System.out.print("Introduce el número de clientes (M): ");
            numeroClientes = Entrada.entero();
            System.out.print("Introduce el número de cajas (N): ");
            numeroCajas = Entrada.entero();
            if (numeroClientes < 1) {
                throw new IllegalArgumentException("ERROR: El número de clientes debe ser mayor que 0.");
            }
            if (numeroCajas < 1) {
                throw new IllegalArgumentException("ERROR: El número de cajas debe ser mayor que 0.");
            }
        }

        SuperMarket superMarket = new SuperMarket(numeroCajas, numeroClientes);
        superMarket.abrir();
    }
}
