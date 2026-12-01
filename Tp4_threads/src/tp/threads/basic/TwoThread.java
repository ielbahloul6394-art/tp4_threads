package tp.threads.basic;

public class TwoThread extends Thread {

    @Override
    public void run() {
        try {
            // Delai initial aleatoire entre 0 et 1000 ms
            long startDelay = (long) (Math.random() * 1000);
            Thread.sleep(startDelay);

            // Compter de 1 a 10
            for (int i = 1; i <= 10; i++) {
                System.out.println(Thread.currentThread().getName() + " : " + i);

                // Pause aleatoire entre 0 et 5000 ms
                long pause = (long) (Math.random() * 5000);
                Thread.sleep(pause);
            }

            System.out.println("*** " + Thread.currentThread().getName()
                    + " a fini de compter jusqu'a 10");

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static void main(String[] args) {

        int n = 3;

        // Lire le nombre de threads
        if (args.length > 0) {
            try {
                n = Integer.parseInt(args[0]);
            } catch (NumberFormatException e) {
                System.out.println("Parametre invalide, utilisation de n=3 par defaut.");
            }
        }

        // Limiter le nombre de threads
        if (n < 1) n = 1;
        if (n > 10) n = 10;

        TwoThread[] threads = new TwoThread[n];

        // Creer et lancer les threads
        for (int i = 0; i < n; i++) {
            threads[i] = new TwoThread();
            threads[i].setName("Thread " + (i + 1));
            threads[i].start();
        }

        // Attendre la fin de tous les threads
        for (int i = 0; i < n; i++) {
            try {
                threads[i].join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        System.out.println("Tous les threads ont termine.");
    }
}
