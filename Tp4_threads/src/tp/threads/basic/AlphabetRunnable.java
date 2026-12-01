package tp.threads.basic;


public class AlphabetRunnable implements Runnable {

    @Override
    public void run() {
        for (char a = 'A'; a <= 'Z'; a++) {
            System.out.print(a);

            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }

        System.out.println();
    }
}
