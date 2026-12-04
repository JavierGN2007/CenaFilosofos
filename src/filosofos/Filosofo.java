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
        int palilloUno = 0;
        int palilloDos = 0;
        // Indica que el filósofo ha terminado de pensar y pasa a estar hambriento
        System.out.println("El filósofo " + (id + 1) + " está hambriento...");

        // Para evitar el interbloqueo, los filósofos pares piden primero el palillo de la izquierda y luego el de la dercha
        // Los impares, piden primero el de la derecha y luego el de la izquierda
        if(id % 2 == 0){
            palilloUno = izquierdo;
            palilloDos = derecho;
        } else {
            palilloUno = derecho;
            palilloDos = izquierdo;
        }

        // Adquiere el primer palillo hasta que haya permiso disponible
        palillos[palilloUno].acquire();

        try {
            // Adquiere el segundo palillo mientras tiene el primero
            palillos[palilloDos].acquire();

                try {
                    // El filósofo ya tiene los dos palillos y puede comer
                    System.out.println("El filósofo " + (id + 1) + " está comiendo con los palillos " + (izquierdo + 1) + " y " + (derecho + 1));
                    Thread.sleep(500 + ThreadLocalRandom.current().nextInt(1000));

                } finally {
                    // Libera el segundo palillo
                    palillos[palilloDos].release();
                }
        } finally {
            // Libera el primer palillo
            palillos[palilloUno].release();
        }

        // Confirma que ámbos palillos ya están libres
        System.out.println("El filósofo " + (id + 1) + " ha terminado de comer. Los palillos " + (izquierdo + 1) + " y " + (derecho + 1) + " están libres");
    }
}
