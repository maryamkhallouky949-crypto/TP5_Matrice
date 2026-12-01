
package matrice;

public class ThreadSom extends Thread {

    private int[] t;
    public int som = 0;
    private int numeroLigne;

    public ThreadSom(int[] t, int numeroLigne) {
        this.t = t;
        this.numeroLigne = numeroLigne;

        // Donner un nom au thread
        this.setName("T-Ligne-" + numeroLigne);
    }

    @Override
    public void run() {

        System.out.println(
            "[START] " + getName()
            + " -> traite la ligne " + numeroLigne
        );

        for (int i = 0; i < t.length; i++) {

            som += t[i];

            // Petite pause pour visualiser le parallélisme
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }

        System.out.println(
            "[END] " + getName()
            + " -> ligne " + numeroLigne
            + " somme = " + som
        );
    }
}