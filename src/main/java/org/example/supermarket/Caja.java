package org.example.supermarket;

import java.util.Objects;

/**
 * Caja del supermercado: un solo cliente a la vez.
 */
public class Caja {

    private static final long TIEMPO_ATENCION_MS = 500;

    private final int numero;
    private final SuperMarket superMarket;

    public Caja(int numero, SuperMarket superMarket) {
        if (numero < 1) {
            throw new IllegalArgumentException("ERROR: El número de caja debe ser mayor que 0.");
        }
        Objects.requireNonNull(superMarket, "ERROR: El supermercado no puede ser nulo.");
        this.numero = numero;
        this.superMarket = superMarket;
    }

    public int getNumero() {
        return numero;
    }

    // método sincronizado (monitor): un cliente a la vez por caja
    public synchronized void cobrar(int idCliente, double importe) {
        System.out.println("Cliente " + idCliente + " está pagando en la caja " + numero
                + " (" + String.format("%.2f", importe) + " \u20AC).");
        try {
            Thread.sleep(TIEMPO_ATENCION_MS);
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
            System.out.println("La atención en la caja " + numero + " ha sido interrumpida.");
            Thread.currentThread().interrupt();
        }
        // actualiza las ganancias del supermercado
        superMarket.sumarResultados(importe);
        System.out.println("Cliente " + idCliente + " ha terminado en la caja " + numero + ".");
    }
}
