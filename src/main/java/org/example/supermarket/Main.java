package org.example.supermarket;

import org.iesalandalus.programacion.utilidades.Entrada;


public class Main {

    public static void main(String[] args) {
        int numeroClientes;
        int numeroCajas;

        if (args.length >= 2) {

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
