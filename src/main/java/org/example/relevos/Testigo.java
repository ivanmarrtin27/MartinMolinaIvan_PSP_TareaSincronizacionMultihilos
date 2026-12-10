package org.example.relevos;

public class Testigo {

    private int siguiente = 0;
    private boolean carreraIniciada = false;

    /**
     * El corredor espera hasta que le toque su turno y la carrera haya empezado.
     */
    public synchronized void esperarTurno(int numeroHilo) {
        while (!carreraIniciada || siguiente != numeroHilo) {
            try {
                wait();
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
                System.out.println("La espera del turno ha sido interrumpida.");
                Thread.currentThread().interrupt();
            }
        }
    }

    /**
     * Da la salida: el hilo 1 puede empezar a correr.
     */
    public synchronized void iniciarCarrera() {
        carreraIniciada = true;
        siguiente = 1;
        notifyAll();
    }

    /**
     * Pasa el testigo al siguiente corredor.
     */
    public synchronized void pasarTestigo() {
        siguiente++;
        notifyAll();
    }
}
