package org.example.supermarket;

import java.util.Objects;
import java.util.Random;

/**
 * Hilo cliente: compra, elige caja y paga.
 */
public class Cliente implements Runnable {

    private static final int TIEMPO_COMPRA_MIN_MS = 500;
    private static final int TIEMPO_COMPRA_MAX_MS = 2000;
    private static final double PAGO_MIN = 1.0;
    private static final double PAGO_MAX = 100.0;

    private final int id;
    private final Caja[] cajas;
    private final Random generador;

    public Cliente(int id, Caja[] cajas) {
        if (id < 1) {
            throw new IllegalArgumentException("ERROR: El identificador del cliente debe ser mayor que 0.");
        }
        Objects.requireNonNull(cajas, "ERROR: El array de cajas no puede ser nulo.");
        if (cajas.length == 0) {
            throw new IllegalArgumentException("ERROR: Debe existir al menos una caja.");
        }
        this.id = id;
        this.cajas = cajas;
        this.generador = new Random();
    }

    @Override
    public void run() {
        // simula el tiempo de compra (aleatorio)
        try {
            int tiempoCompra = TIEMPO_COMPRA_MIN_MS
                    + generador.nextInt(TIEMPO_COMPRA_MAX_MS - TIEMPO_COMPRA_MIN_MS + 1);
            System.out.println("Cliente " + id + " está comprando...");
            Thread.sleep(tiempoCompra);
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
            System.out.println("El cliente " + id + " ha sido interrumpido mientras compraba.");
            Thread.currentThread().interrupt();
            return;
        }

        // elige una caja al azar y calcula el importe
        int indiceCaja = generador.nextInt(cajas.length);
        double importe = PAGO_MIN + (PAGO_MAX - PAGO_MIN) * generador.nextDouble();
        importe = Math.round(importe * 100.0) / 100.0;

        System.out.println("Cliente " + id + " se coloca en la cola de la caja "
                + cajas[indiceCaja].getNumero() + ".");
        // paga en la caja (synchronized dentro de cobrar)
        cajas[indiceCaja].cobrar(id, importe);
    }
}
