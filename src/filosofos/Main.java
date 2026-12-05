package filosofos;

import java.util.concurrent.Semaphore;

public class Main {

    public static void main (String[] args){
        // Número total de filósofos y de palillos
        int filosofos = 5;
        int palillos = 5;

        // Array de semáforos que representa cada palillo compartido
        Semaphore[] Spalillos = new Semaphore[filosofos];

        // Inicializa cada palillo con un semáforo binario para evitar inanición
        for(int i = 0; i < filosofos; i++){
            Spalillos[i] = new Semaphore(1, true);
        }

        // Crea cada filósofo con su id y los palillos, lo asocia a un hilo y lo inicia
        for(int i = 0; i < filosofos; i++){
            Filosofo filo = new Filosofo (i, Spalillos);

            Thread t = new Thread(filo);

            t.start();
        }
    }

}
