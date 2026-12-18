public class MainTest {
    public static void main(String[] args){
        // test état de départ
        EtatJeu e_init = new EtatJeu(EtatJeu.INITIAL);
        System.out.println("Plateau au début :");
        e_init.getPlateau().afficher();
        System.out.println("Tour du blanc : " + e_init.getTourBlanc());

        // Test 1 : mouvement ok
        System.out.println("\n--- Test 1 : Blanc avance (1,0) -> (2,0) ---");
        EtatJeu res1 = e_init.successeur(Joueur.joueurBlanc, 1, 0, 0);
        if (res1 != EtatJeu.ECHEC) {
            res1.getPlateau().afficher();
            System.out.println("Tour blanc après : " + res1.getTourBlanc());
        } else {
            System.out.println("Bug : devrait marcher");
        }

        // Test 2 : mauvais tour
        System.out.println("\n--- Test 2 : Noir essaie de tricher (tour du blanc) ---");
        EtatJeu res2 = e_init.successeur(Joueur.joueurNoir, 6, 0, 0);
        if (res2 == EtatJeu.ECHEC) {
            System.out.println("OK : refusé");
        } else {
            System.out.println("Bug : a accepté le coup du noir");
        }

        // Test 3 : collision
        System.out.println("\n--- Test 3 : Bloqué par un pion noir ---");
        // On travaille sur une copie pour pas polluer les autres tests
        EtatJeu e_test3 = new EtatJeu(e_init);
        e_test3.modifie(2, 0, Joueur.joueurNoir);
        e_test3.getPlateau().afficher();
        EtatJeu res3 = e_test3.successeur(Joueur.joueurBlanc, 1, 0, 0);
        if (res3 == EtatJeu.ECHEC) {
            System.out.println("OK : bloqué");
        } else {
            System.out.println("Bug : est passé à travers !");
        }

        // Test 4 : capture
        System.out.println("\n--- Test 4 : Capture en diagonale ---");
        EtatJeu e_test4 = new EtatJeu(e_init);
        e_test4.modifie(2, 0, Joueur.joueurNoir); // met une cible
        EtatJeu res4 = e_test4.successeur(Joueur.joueurBlanc, 1, 1, -1); 
        if (res4 != EtatJeu.ECHEC) {
            System.out.println("OK : capture réussie");
            res4.getPlateau().afficher();
        } else {
            System.out.println("Bug : capture refusée");
        }

        // Test étape 4
        System.out.println("\n--- Test Étape 4 : Tous les coups de Blanc ---");
        java.util.List<EtatJeu> coups = e_init.tousLesSuccesseurs(Joueur.joueurBlanc);
        System.out.println("Nombre de coups trouvés : " + coups.size());
        // au début, chaque pion (8) peut avancer de 3 manières (mais là on est au bord)
        // en (1,0) il peut aller en (2,0) et (2,1). etc.
        if (coups.size() > 0) {
            System.out.println("OK : Des coups ont été trouvés.");
        } else {
            System.out.println("Bug : Aucun coup trouvé pour blanc !");
        }
    }
}
