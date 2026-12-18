public class ComparaisonEval {
    
    // Fait jouer deux IA avec des paramètres différents
    // Retourne le gagnant
    public static Gagnant match(double p1a, double p2a, double p1b, double p2b, int prof, boolean aCommence) {
        EtatJeu e = new EtatJeu(EtatJeu.INITIAL);
        while (e.etatFinal() == Gagnant.AUCUN) {
            Joueur courant = e.getTourBlanc() ? Joueur.joueurBlanc : Joueur.joueurNoir;
            boolean estIA_A = (e.getTourBlanc() && aCommence) || (!e.getTourBlanc() && !aCommence);
            
            if (estIA_A) {
                e = e.meilleurCoupParam(courant, prof, p1a, p2a);
            } else {
                e = e.meilleurCoupParam(courant, prof, p1b, p2b);
            }
        }
        return e.etatFinal();
    }

    public static void main(String[] args) {
        int prof = 2;
        // Eval A: Naive (1, 0)
        // Eval B: Avancée (1, 0.5)
        System.out.println("Comparaison de Eval A (1, 0) et Eval B (1, 0.5) à profondeur " + prof);
        
        // Match 1: A est Blanc
        Gagnant g1 = match(1.0, 0.0, 1.0, 0.5, prof, true);
        System.out.println("Match 1 (A=Blanc) : Gagnant = " + g1);
        
        // Match 2: B est Blanc
        Gagnant g2 = match(1.0, 0.0, 1.0, 0.5, prof, false);
        System.out.println("Match 2 (B=Blanc) : Gagnant = " + g2);
        
        if ((g1 == Gagnant.BLANC && g2 == Gagnant.NOIR)) {
            System.out.println("Résultat : Eval A est meilleure !");
        } else if ((g1 == Gagnant.NOIR && g2 == Gagnant.BLANC)) {
            System.out.println("Résultat : Eval B est meilleure !");
        } else {
            System.out.println("Résultat : Égalité ou pas clair.");
        }
    }
}
