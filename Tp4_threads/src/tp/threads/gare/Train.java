
package tp.threads.gare;

public class Train extends Thread {
    private final Gare gare;
    private final long delaiArrivee;
    private final long delaiStation;
    private final int places;

    public Train(Gare gare, int places,
                 long arriveeMs, long stationMs) {

        this.gare = gare;
        this.delaiArrivee = arriveeMs;
        this.delaiStation = stationMs;
        this.places = places;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(delaiArrivee);

            gare.arriveeTrain(places);

            Thread.sleep(delaiStation);

            gare.departTrain();

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
