package org.example.relevos;

import java.util.Objects;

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
        // Esperamos la señal de salida y nuestro turno con el testigo.
        testigo.esperarTurno(numeroHilo);

        System.out.println("Soy el hilo " + numeroHilo + ", corriendo...");

        try {
            Thread.sleep(TIEMPO_CARRERA_MS);
        } catch (InterruptedException e) {
            System.out.println(e.getMessage());
            System.out.println("El hilo " + numeroHilo + " ha sido interrumpido mientras corría.");
            Thread.currentThread().interrupt();
        }

        if (numeroHilo < NUMERO_CORREDORES) {
            System.out.println("Terminé. Paso el testigo al hilo " + (numeroHilo + 1));
            testigo.pasarTestigo();
        } else {
            System.out.println("Terminé!");
            testigo.pasarTestigo();
        }
    }
}
