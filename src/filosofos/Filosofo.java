package filosofos;

import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadLocalRandom;

// La clase representa a un filosofo que alterna entre pensar y comer con semáforos
public class Filosofo implements Runnable {
    private final int id; // Identificador del filosofo para saber su posición en la mesa
    private final Semaphore[] palillos; // Array de semáforos en el que cada semáforo controla el acceso exclusivo a un palillo

    public Filosofo(int id, Semaphore[] palillos) {
        this.id = id;
        this.palillos = palillos;
    }

    @Override
    public void run() {
        int izquierdo = id;
        int derecho = (id + 1) % palillos.length; // El resto (%) simula la mesa para que el último filósofo comparta palillo con el primero

        try {
            // Repite el ciclo de pensar y comer mientras el hilo no haya sido interrumpido
            while(!Thread.currentThread().isInterrupted()){
                pensar();
                comer(izquierdo, derecho);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    // Simula el tiempo de reflexión con una pausa aleatorio en milisegundos
    private void pensar() throws InterruptedException {
        System.out.println("El filósofo " + (id + 1) + " está pensando...");

        Thread.sleep(500 + ThreadLocalRandom.current().nextInt(1000));
    }

    private void comer(int izquierdo, int derecho) throws InterruptedException {
        System.out.println("El filósofo " + (id + 1) + " está hambriento...");
    }
}
