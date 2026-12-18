import java.util.Scanner;

public class JeuHumain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EtatJeu e = new EtatJeu(EtatJeu.INITIAL);
        
        System.out.println("--- Bienvenue dans Breakthrough ---");
        
        // boucle de jeu
        while (e.etatFinal() == Gagnant.AUCUN) {
            e.getPlateau().afficher();
            Joueur courant = e.getTourBlanc() ? Joueur.joueurBlanc : Joueur.joueurNoir;
            System.out.println("\nC'est au tour du joueur : " + courant);
            
            boolean coupValide = false;
            while (!coupValide) {
                try {
                    System.out.print("Entrez la ligne (l) : ");
                    int l = sc.nextInt();
                    System.out.print("Entrez la colonne (c) : ");
                    int c = sc.nextInt();
                    System.out.print("Entrez le décalage (d, -1/0/1) : ");
                    int d = sc.nextInt();
                    
                    EtatJeu suivant = e.successeur(courant, l, c, d);
                    
                    if (suivant != EtatJeu.ECHEC) {
                        e = suivant;
                        coupValide = true;
                    } else {
                        System.out.println("Coup illégal ! Recommencez.");
                    }
                } catch (Exception err) {
                    System.out.println("Saisie invalide (utilisez des nombres).");
                    sc.nextLine(); // vide le tampon
                }
            }
        }
        
        // fin du jeu
        e.getPlateau().afficher();
        Gagnant g = e.etatFinal();
        System.out.println("\nFélicitations ! Le gagnant est : " + g);
        sc.close();
    }
}
