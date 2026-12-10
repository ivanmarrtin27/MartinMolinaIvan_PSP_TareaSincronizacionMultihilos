package org.example.relevos;

/**
 * Recurso compartido (monitor) que controla el turno del testigo.
 */
public class Testigo {

    // corredor al que le toca el turno
    private int siguiente = 0;
    private boolean carreraIniciada = false;

    /**
     * El corredor espera hasta que la carrera arranque y sea su turno.
     */
    public synchronized void esperarTurno(int numeroHilo) {
        // mientras no sea su turno o no haya salida, espera
        while (!carreraIniciada || siguiente != numeroHilo) {
            try {
                // el hilo se pone en la cola de espera wait del objeto
                wait();
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
                System.out.println("La espera del turno ha sido interrumpida.");
                Thread.currentThread().interrupt();
            }
        }
    }

    /**
     * Da la salida y despierta a los corredores en espera.
     */
    public synchronized void iniciarCarrera() {
        carreraIniciada = true;
        siguiente = 1;
        // despierta a todos; solo el 1 continúa
        notifyAll();
    }

    /**
     * Pasa el testigo al siguiente corredor.
     */
    public synchronized void pasarTestigo() {
        siguiente++;
        // notifyAll porque varios hilos pueden estar en wait
        notifyAll();
    }
}
