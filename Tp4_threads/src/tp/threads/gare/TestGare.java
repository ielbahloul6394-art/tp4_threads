
package tp.threads.gare;

public class TestGare {
    public static void main(String[] args) {

        Gare gare = new Gare();

        for (int i = 1; i <= 5; i++) {
            Thread t = new Thread(
                new Passager("Passager-" + i, gare)
            );

            t.start();
        }

        Train train = new Train(gare, 3, 3000, 2000);

        train.start();
    }
}

