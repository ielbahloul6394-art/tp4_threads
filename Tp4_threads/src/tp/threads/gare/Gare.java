
package tp.threads.gare;

public class Gare {
    private boolean trainPresent = false;
    private int capacite = 0;

    public synchronized void attendreTrain(String nomPassager)
            throws InterruptedException {

        System.out.println(nomPassager + " : j'attends le train.");

        while (!trainPresent || capacite <= 0) {
            wait();
        }

        capacite--;

        System.out.println(nomPassager
                + " : j'embarque (places restantes = "
                + capacite + ")");
    }

    public synchronized void arriveeTrain(int places) {
        trainPresent = true;
        capacite = places;

        System.out.println("Le train arrive avec "
                + places + " places.");

        notifyAll();
    }

    public synchronized void departTrain() {
        trainPresent = false;

        System.out.println("Le train est reparti.");
    }
}
