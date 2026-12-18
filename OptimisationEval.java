import java.util.Random;

public class OptimisationEval {
    
    // On va faire un tournoi entre 8 jeux de paramètres
    public static void main(String[] args) {
        int p = 8;
        double[][] population = new double[p][2];
        Random rnd = new Random();
        
        System.out.println("Génération de " + p + " paramètres aléatoires...");
        for (int i = 0; i < p; i++) {
            population[i][0] = 1.0; // Poids pion fixe
            population[i][1] = rnd.nextDouble() * 2.0; // Poids avancement entre 0 et 2
            System.out.println("IA " + i + " : (" + population[i][0] + ", " + population[i][1] + ")");
        }
        
        // Tournoi éliminatoire
        int prof = 1; // petite profondeur pour aller vite
        int participants = p;
        while (participants > 1) {
            System.out.println("\n--- Tour de tournoi avec " + participants + " participants ---");
            double[][] vainqueurs = new double[participants/2][2];
            for (int i = 0; i < participants; i += 2) {
                System.out.print("Match IA " + i + " vs IA " + (i+1) + " : ");
                Gagnant g = match(population[i], population[i+1], prof);
                if (g == Gagnant.BLANC) { // Le premier est Blanc dans notre match simplifié
                    vainqueurs[i/2] = population[i];
                    System.out.println("Vainqueur IA " + i);
                } else {
                    vainqueurs[i/2] = population[i+1];
                    System.out.println("Vainqueur IA " + (i+1));
                }
            }
            population = vainqueurs;
            participants /= 2;
        }
        
        System.out.println("\nLa meilleure IA trouvée a pour paramètres : (" + population[0][0] + ", " + population[0][1] + ")");
    }
    
    public static Gagnant match(double[] ia1, double[] ia2, int prof) {
        EtatJeu e = new EtatJeu(EtatJeu.INITIAL);
        while (e.etatFinal() == Gagnant.AUCUN) {
            Joueur courant = e.getTourBlanc() ? Joueur.joueurBlanc : Joueur.joueurNoir;
            double[] params = e.getTourBlanc() ? ia1 : ia2;
            e = e.meilleurCoupParam(courant, prof, params[0], params[1]);
        }
        return e.etatFinal();
    }
}
