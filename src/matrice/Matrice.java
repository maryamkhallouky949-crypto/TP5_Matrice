
package matrice;

public class Matrice {

    // Méthode pour afficher la matrice
    static void affiche(int[][] t) {

        for (int i = 0; i < t.length; i++) {

            for (int j = 0; j < t[i].length; j++) {
                System.out.print(t[i][j] + "\t");
            }

            System.out.println();
        }
    }

    public static void main(String[] args)
            throws InterruptedException {

        // 1. Lire n (10 par défaut)
        int n = Integer.parseInt(
            args.length > 0 ? args[0] : "10"
        );

        // 2. Créer une matrice n x n
        int[][] m = new int[n][n];

        // 3. Tableau des sommes des lignes
        int[] som = new int[n];

        // 4. Remplir la matrice avec des valeurs aléatoires
        for (int i = 0; i < n; i++) {

            for (int j = 0; j < n; j++) {
                m[i][j] = (int) (Math.random() * 10);
            }
        }

        // 5. Afficher la matrice
        System.out.println("===== MATRICE =====");
        affiche(m);

        // 6. Créer un tableau de threads
        ThreadSom[] threadSoms = new ThreadSom[n];

        // 7. Créer et démarrer un thread par ligne
        System.out.println("\n===== EXECUTION DES THREADS =====");

        for (int i = 0; i < n; i++) {

            threadSoms[i] = new ThreadSom(m[i], i);

            threadSoms[i].start();
        }

        // 8. Attendre la fin de tous les threads
        for (int i = 0; i < n; i++) {
            threadSoms[i].join();
        }

        // 9. Récupérer les sommes de chaque ligne
        System.out.println("\n===== SOMMES DES LIGNES =====");

        for (int i = 0; i < n; i++) {
            som[i] = threadSoms[i].som;

            System.out.println("Ligne " + i + " -> " + som[i]);
        }

        // 10. Calculer la somme totale
        int total = 0;

        for (int i = 0; i < n; i++) {
            total += som[i];
        }

        // 11. Afficher le résultat final
        System.out.println("\n===== RESULTAT FINAL =====");
        System.out.println("Somme = " + total);
    }
}