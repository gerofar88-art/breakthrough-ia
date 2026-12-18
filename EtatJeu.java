/*
EtatJeu.java
Classe décrivant une configuration du jeu (le joueur dont c'est le tour ainsi que l'état du plateau de jeu).
Auteur: Rémi PALLEN.
Date de la dernière version: 03/02/2026.
 */

import java.util.ArrayList;
import java.util.List;

public class EtatJeu {
    private int largeur; /*Désigne le nombre de colonne du plateau de jeu*/
    private Plateau  plateau;
    private boolean tourBlanc; /*=true si c'est le tour du Joueur blanc, false sinon.*/

    public static final EtatJeu INITIAL;
    public static final EtatJeu ECHEC;

    static {
        INITIAL = new EtatJeu(8);
        ECHEC = new EtatJeu(-1);
    }

	//les getters pour accéder au attributs
    public int getLargeur() {return this.largeur;};
    public boolean getTourBlanc() {return this.tourBlanc;};
    public Plateau getPlateau() {return this.plateau;};

	//constructeur
    public EtatJeu (int largeur) {
        if (largeur > 0) {
            this.largeur=largeur;
            this.plateau=new Plateau(largeur);
            this.tourBlanc=true; /*Le joueur Blanc commence.*/
        } else {
            this.largeur = -1;
            this.plateau = null;
        }
    }

    /* Copie de l'état pour pas modifier l'original */
    public EtatJeu (EtatJeu e) {
        this.largeur = e.largeur;
        if (e.plateau != null) {
            this.plateau = new Plateau(e.plateau);
        }
        this.tourBlanc = e.tourBlanc;
    }
	// change un pion sur une case
    public void modifie(int x,int y, Joueur j) {
	getPlateau().modifie(x,y,j);
    }


    public Gagnant etatFinal() { /* est-ce que quelqu'un a gagné ? */
	for (int k=0;k<getLargeur();k++) {
		// pion noir sur la ligne du haut (0) ?
	    if (getPlateau().getCase(0,k)==Joueur.joueurNoir) {
		return Gagnant.NOIR;
	    }
	}
	for (int k=0;k<largeur;k++) {
		// pion blanc sur la ligne du bas (7) ?
	    if (getPlateau().getCase(7,k)==Joueur.joueurBlanc) {
		return Gagnant.BLANC;
	    }
	}
	return Gagnant.AUCUN;
    }

    /*---------------------------------------------Ne programmez qu'en dessous de cette ligne là! (Sauf pour l'importation de modules)------------------------------------------------------------------*/

    public EtatJeu successeur(Joueur j, int l, int c, int d) {
        // on check si l'état est valide
        if (this == ECHEC || this.plateau == null) return ECHEC;

        // c'est bien à son tour de jouer ?
        if (j == Joueur.joueurBlanc && !this.tourBlanc) return ECHEC;
        if (j == Joueur.joueurNoir && this.tourBlanc) return ECHEC;

        // on sort pas du plateau au départ
        if (l < 0 || l >= 8 || c < 0 || c >= this.largeur) return ECHEC;

        // il a bien un pion là ?
        if (this.plateau.getCase(l, c) != j) return ECHEC;

        // calcul destination
        int sens = (j == Joueur.joueurNoir) ? -1 : 1;
        int l2 = l + sens;
        int c2 = c + d;

        // destination dans le plateau ?
        if (l2 < 0 || l2 >= 8 || c2 < 0 || c2 >= this.largeur) return ECHEC;

        // d doit être -1, 0 ou 1
        if (d < -1 || d > 1) return ECHEC;

        Joueur cible = this.plateau.getCase(l2, c2);

        // règles de déplacement
        if (d == 0) {
            // avance tout droit : faut que ça soit vide
            if (cible != null) return ECHEC;
        } else {
            // diagonale : vide ou pion ennemi
            if (cible == j) return ECHEC; // peut pas manger son propre pion
        }

        // si on arrive ici c'est que c'est bon, on crée le nouvel état
        EtatJeu nouv = new EtatJeu(this);
        nouv.plateau.modifie(l, c, null); // vider case départ
        nouv.plateau.modifie(l2, c2, j); // mettre pion à l'arrivée
        nouv.tourBlanc = !this.tourBlanc; // changer de tour

        return nouv;
    }

    // étape 4 : liste tous les états possibles pour le joueur j
    public List<EtatJeu> tousLesSuccesseurs(Joueur j) {
        List<EtatJeu> liste = new ArrayList<>();
        
        for (int l = 0; l < 8; l++) {
            for (int c = 0; c < this.largeur; c++) {
                // si c'est un pion à j
                if (this.plateau.getCase(l, c) == j) {
                    // on teste les 3 directions (gauche, tout droit, droite)
                    for (int d = -1; d <= 1; d++) {
                        EtatJeu s = successeur(j, l, c, d);
                        // si le coup est autorisé, on l'ajoute
                        if (s != ECHEC) {
                            liste.add(s);
                        }
                    }
                }
            }
        }
        return liste;
    }

    // étape 6 : fonction d'évaluation naïve (nb pions j - nb pions adverses)
    public double eval0(Joueur j) {
        return evalParam(j, 1.0, 0.0);
    }

    // Fonction d'évaluation paramétrée pour l'étape 8 et 9
    // p1 : poids d'un pion, p2 : bonus pour l'avancement
    public double evalParam(Joueur j, double p1, double p2) {
        int nj = 0;
        int nadvers = 0;
        double avancementJ = 0;
        double avancementAdvers = 0;
        Joueur advers = j.autreJoueur();

        for (int l = 0; l < 8; l++) {
            for (int c = 0; c < this.largeur; c++) {
                Joueur p = this.plateau.getCase(l, c);
                if (p == j) {
                    nj++;
                    // plus on est proche de la ligne adverse, mieux c'est
                    int dist = (j == Joueur.joueurBlanc) ? l : (7 - l);
                    avancementJ += dist;
                } else if (p == advers) {
                    nadvers++;
                    int dist = (advers == Joueur.joueurBlanc) ? l : (7 - l);
                    avancementAdvers += dist;
                }
            }
        }
        return (nj - nadvers) * p1 + (avancementJ - avancementAdvers) * p2;
    }

    // Alphabeta avec paramètres d'éval
    public double alphabetaParam(Joueur j, int profondeur, double alpha, double beta, boolean max, double p1, double p2) {
        Gagnant g = etatFinal();
        if (g != Gagnant.AUCUN) {
            if ((j == Joueur.joueurBlanc && g == Gagnant.BLANC) || (j == Joueur.joueurNoir && g == Gagnant.NOIR))
                return 1000 + profondeur;
            return -1000 - profondeur;
        }
        if (profondeur == 0) return evalParam(j, p1, p2);

        Joueur courant = max ? j : j.autreJoueur();
        List<EtatJeu> succs = tousLesSuccesseurs(courant);

        if (max) {
            double v = Double.NEGATIVE_INFINITY;
            for (EtatJeu s : succs) {
                v = Math.max(v, s.alphabetaParam(j, profondeur - 1, alpha, beta, false, p1, p2));
                alpha = Math.max(alpha, v);
                if (beta <= alpha) break;
            }
            return v;
        } else {
            double v = Double.POSITIVE_INFINITY;
            for (EtatJeu s : succs) {
                v = Math.min(v, s.alphabetaParam(j, profondeur - 1, alpha, beta, true, p1, p2));
                beta = Math.min(beta, v);
                if (beta <= alpha) break;
            }
            return v;
        }
    }

    public EtatJeu meilleurCoupParam(Joueur j, int prof, double p1, double p2) {
        List<EtatJeu> succs = tousLesSuccesseurs(j);
        EtatJeu best = ECHEC;
        double maxVal = Double.NEGATIVE_INFINITY;
        for (EtatJeu s : succs) {
            double v = s.alphabetaParam(j, prof - 1, Double.NEGATIVE_INFINITY, Double.POSITIVE_INFINITY, false, p1, p2);
            if (v > maxVal) {
                maxVal = v;
                best = s;
            }
        }
        return best;
    }

    // Minimax simple
    public double minimax(Joueur j, int profondeur, boolean max) {
        Gagnant g = etatFinal();
        if (g != Gagnant.AUCUN) {
            if ((j == Joueur.joueurBlanc && g == Gagnant.BLANC) || (j == Joueur.joueurNoir && g == Gagnant.NOIR))
                return 1000 + profondeur; // gagne
            return -1000 - profondeur; // perd
        }
        if (profondeur == 0) return eval0(j);

        Joueur courant = max ? j : j.autreJoueur();
        List<EtatJeu> succs = tousLesSuccesseurs(courant);

        if (max) {
            double res = Double.NEGATIVE_INFINITY;
            for (EtatJeu s : succs) {
                res = Math.max(res, s.minimax(j, profondeur - 1, false));
            }
            return res;
        } else {
            double res = Double.POSITIVE_INFINITY;
            for (EtatJeu s : succs) {
                res = Math.min(res, s.minimax(j, profondeur - 1, true));
            }
            return res;
        }
    }

    // étape 7 : Minimax avec élagage Alpha-Beta
    public double alphabeta(Joueur j, int profondeur, double alpha, double beta, boolean max) {
        Gagnant g = etatFinal();
        if (g != Gagnant.AUCUN) {
            if ((j == Joueur.joueurBlanc && g == Gagnant.BLANC) || (j == Joueur.joueurNoir && g == Gagnant.NOIR))
                return 1000 + profondeur;
            return -1000 - profondeur;
        }
        if (profondeur == 0) return eval0(j);

        Joueur courant = max ? j : j.autreJoueur();
        List<EtatJeu> succs = tousLesSuccesseurs(courant);

        if (max) {
            double v = Double.NEGATIVE_INFINITY;
            for (EtatJeu s : succs) {
                v = Math.max(v, s.alphabeta(j, profondeur - 1, alpha, beta, false));
                alpha = Math.max(alpha, v);
                if (beta <= alpha) break; // coupure beta
            }
            return v;
        } else {
            double v = Double.POSITIVE_INFINITY;
            for (EtatJeu s : succs) {
                v = Math.min(v, s.alphabeta(j, profondeur - 1, alpha, beta, true));
                beta = Math.min(beta, v);
                if (beta <= alpha) break; // coupure alpha
            }
            return v;
        }
    }

    // Trouve le meilleur coup avec alphabeta
    public EtatJeu meilleurCoup(Joueur j, int prof) {
        List<EtatJeu> succs = tousLesSuccesseurs(j);
        EtatJeu best = ECHEC;
        double maxVal = Double.NEGATIVE_INFINITY;

        for (EtatJeu s : succs) {
            double v = s.alphabeta(j, prof - 1, Double.NEGATIVE_INFINITY, Double.POSITIVE_INFINITY, false);
            if (v > maxVal) {
                maxVal = v;
                best = s;
            }
        }
        return best;
    }
}
