public class JeuIAvsIA {
    public static void main(String[] args) {
        EtatJeu e = new EtatJeu(EtatJeu.INITIAL);
        int p1 = 2; // IA 1
        int p2 = 3; // IA 2
        
        System.out.println("--- Breakthrough : IA vs IA ---");
        System.out.println("IA Blanc (p=" + p1 + ") vs IA Noir (p=" + p2 + ")");
        
        while (e.etatFinal() == Gagnant.AUCUN) {
            e.getPlateau().afficher();
            Joueur courant = e.getTourBlanc() ? Joueur.joueurBlanc : Joueur.joueurNoir;
            int prof = e.getTourBlanc() ? p1 : p2;
            
            System.out.println("\nL'IA " + courant + " réfléchit...");
            long t1 = System.currentTimeMillis();
            e = e.meilleurCoup(courant, prof);
            long t2 = System.currentTimeMillis();
            System.out.println("Coup joué en " + (t2-t1) + "ms");
            
            // On peut mettre une petite pause pour voir le plateau
            try { Thread.sleep(500); } catch (Exception ex) {}
        }
        
        e.getPlateau().afficher();
        System.out.println("\nFin du match ! Gagnant : " + e.etatFinal());
    }
}
