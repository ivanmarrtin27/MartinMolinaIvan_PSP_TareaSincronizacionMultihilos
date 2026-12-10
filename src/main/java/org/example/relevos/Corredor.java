package org.example.relevos;

import java.util.Objects;

/**
 * Hilo corredor: espera su turno, corre y pasa el testigo.
 */
public class Corredor implements Runnable {

    private static final int NUMERO_CORREDORES = 4;
    private static final long TIEMPO_CARRERA_MS = 2000;

    private final Testigo testigo;
    private final int numeroHilo;

    public Corredor(Testigo testigo, int numeroHilo) {
        Objects.requireNonNull(testigo, "ERROR: El testigo no puede ser nulo.");
        if (numeroHilo < 1 || numeroHilo > NUMERO_CORREDORES) {
            throw new IllegalArgumentException("ERROR: El número de hilo debe estar entre 1 y "
                    + NUMERO_CORREDORES + ".");
        }
        this.testigo = testigo;
        this.numeroHilo = numeroHilo;
    }

    @Override
    public void run() {
        // espera a que le toque el turno
        testigo.esperarTurno(numeroHilo);

        System.out.println("Soy el hilo " + numeroHilo + ", corriendo...");

        // simula el tiempo de carrera
        try {
            Thread.sleep(TIEMPO_CARRERA_MS);
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
            Thread.currentThread().interrupt();
        }

        if (numeroHilo < NUMERO_CORREDORES) {
            System.out.println("Terminé. Paso el testigo al hilo " + (numeroHilo + 1));
        } else {
            System.out.println("Terminé!");
        }

        System.out.println("Espero 2 segundos antes de pasar el testigo...");

        // espera 2 s antes de pasar el testigo
        try {
            Thread.sleep(TIEMPO_CARRERA_MS);
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
            Thread.currentThread().interrupt();
        }

        // libera el turno al siguiente corredor
        testigo.pasarTestigo();
    }
}
