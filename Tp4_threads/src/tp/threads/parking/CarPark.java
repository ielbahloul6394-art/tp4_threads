
package tp.threads.parking;

import java.util.Random;

public class CarPark {

    private int capacity;

    public CarPark(int capacity) {
        this.capacity = capacity;
    }

    public synchronized void arrive() {

        System.out.println(Thread.currentThread().getName() + " arrive");

        while (capacity == 0) {

            System.out.println(Thread.currentThread().getName() + " attend...");

            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }

        capacity--;

        System.out.println(Thread.currentThread().getName()
                + " entre dans le parking [il reste "
                + capacity + " place(s)]");
    }

    public synchronized void depart() {

        System.out.println(Thread.currentThread().getName() + " repart");

        capacity++;

        System.out.println("Une place s'est liberee [il reste "
                + capacity + " place(s)]");

        notifyAll();
    }

    public static void main(String[] args) {

        CarPark carpark = new CarPark(4);
        Random r = new Random();

        for (int i = 0; i < 100; i++) {

            try {
                Thread.sleep(r.nextInt(5) * 1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            new Thread(new Cars("voiture" + i, carpark)).start();
        }
    }
}
