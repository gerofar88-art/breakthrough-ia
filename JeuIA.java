import java.util.Scanner;

public class JeuIA {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EtatJeu e = new EtatJeu(EtatJeu.INITIAL);
        
        System.out.println("--- Breakthrough : Humain vs IA ---");
        System.out.print("Voulez-vous jouer Blanc (commence) ou Noir ? (B/N) : ");
        String rep = sc.nextLine().toUpperCase();
        Joueur humain = rep.equals("N") ? Joueur.joueurNoir : Joueur.joueurBlanc;
        Joueur ia = humain.autreJoueur();
        
        int profondeur = 3; // profondeur par défaut
        
        while (e.etatFinal() == Gagnant.AUCUN) {
            e.getPlateau().afficher();
            Joueur courant = e.getTourBlanc() ? Joueur.joueurBlanc : Joueur.joueurNoir;
            
            if (courant == humain) {
                System.out.println("\nC'est à vous (" + humain + ")");
                boolean ok = false;
                while (!ok) {
                    try {
                        System.out.print("Ligne : ");
                        int l = sc.nextInt();
                        System.out.print("Colonne : ");
                        int c = sc.nextInt();
                        System.out.print("Décalage (-1,0,1) : ");
                        int d = sc.nextInt();
                        EtatJeu s = e.successeur(humain, l, c, d);
                        if (s != EtatJeu.ECHEC) {
                            e = s;
                            ok = true;
                        } else {
                            System.out.println("Coup invalide !");
                        }
                    } catch (Exception err) {
                        System.out.println("Erreur saisie.");
                        sc.nextLine();
                    }
                }
            } else {
                System.out.println("\nL'IA (" + ia + ") réfléchit...");
                long start = System.currentTimeMillis();
                e = e.meilleurCoup(ia, profondeur);
                long end = System.currentTimeMillis();
                System.out.println("L'IA a joué en " + (end - start) + "ms");
            }
        }
        
        e.getPlateau().afficher();
        System.out.println("\nFin du jeu ! Gagnant : " + e.etatFinal());
        sc.close();
    }
}
