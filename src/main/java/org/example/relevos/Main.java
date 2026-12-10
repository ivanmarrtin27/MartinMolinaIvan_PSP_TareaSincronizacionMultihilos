package org.example.relevos;

/**
 * Crea los hilos, da la salida y espera a que terminen.
 */
public class Main {

    private static final int NUMERO_CORREDORES = 4;

    public static void main(String[] args) {
        // recurso compartido por todos los corredores
        Testigo testigo = new Testigo();
        Thread[] hilos = new Thread[NUMERO_CORREDORES];

        // creamos e iniciamos los 4 corredores
        for (int i = 0; i < NUMERO_CORREDORES; i++) {
            int numeroHilo = i + 1;
            hilos[i] = new Thread(new Corredor(testigo, numeroHilo), "Hilo-" + numeroHilo);
            hilos[i].start();
        }

        System.out.println("Todos los hilos creados.");
        System.out.println("Doy la salida!!");
        // da la salida (despierta a los hilos en wait)
        testigo.iniciarCarrera();

        // esperamos a que terminen para terminar el main correctamente
        for (Thread hilo : hilos) {
            try {
                hilo.join();
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
                System.out.println("El hilo principal ha sido interrumpido.");
                Thread.currentThread().interrupt();
            }
        }

        System.out.println("Todos los hilos terminaron.");
    }
}
