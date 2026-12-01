package tp.threads.basic;


public class Alphabet {

    public void affiche() {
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

    public static void main(String[] args) {
        Alphabet A = new Alphabet();
        A.affiche();
    }
}
