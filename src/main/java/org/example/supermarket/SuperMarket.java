package org.example.supermarket;

public class SuperMarket {

    private double resultados;
    private final Caja[] cajas;
    private final int numeroClientes;

    public SuperMarket(int numeroCajas, int numeroClientes) {
        if (numeroCajas < 1) {
            throw new IllegalArgumentException("ERROR: El número de cajas debe ser mayor que 0.");
        }
        if (numeroClientes < 1) {
            throw new IllegalArgumentException("ERROR: El número de clientes debe ser mayor que 0.");
        }

        this.resultados = 0;
        this.numeroClientes = numeroClientes;
        this.cajas = new Caja[numeroCajas];
        for (int i = 0; i < numeroCajas; i++) {
            cajas[i] = new Caja(i + 1, this);
        }
    }

    public synchronized void sumarResultados(double pago) {
        if (pago < 0) {
            throw new IllegalArgumentException("ERROR: El pago no puede ser negativo.");
        }
        resultados += pago;
    }

    public synchronized double getResultados() {
        return resultados;
    }

    public Caja[] getCajas() {
        return cajas;
    }

    public int getNumeroClientes() {
        return numeroClientes;
    }

    public void abrir() {
        Thread[] hilosClientes = new Thread[numeroClientes];

        for (int i = 0; i < numeroClientes; i++) {
            int idCliente = i + 1;
            hilosClientes[i] = new Thread(new Cliente(idCliente, cajas), "Cliente-" + idCliente);
            hilosClientes[i].start();
        }

        for (Thread hilo : hilosClientes) {
            try {
                hilo.join();
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
                System.out.println("El hilo principal ha sido interrumpido.");
                Thread.currentThread().interrupt();
            }
        }

        System.out.println("Supermercado cerrado.");
        System.out.println("Ganancias: " + String.format("%.2f", getResultados()));
    }
}
