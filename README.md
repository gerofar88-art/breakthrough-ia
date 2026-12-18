# Breakthrough — IA de jeu en Java

Projet d'intelligence artificielle autour du jeu de plateau **Breakthrough** (L2 Informatique, semestre 4, Université de Lorraine, 2026).

Le programme permet de jouer au jeu en console et compare plusieurs approches d'IA fondées sur **Minimax** avec **élagage alpha-bêta**.

## Fonctionnalités

- Règles complètes de Breakthrough sur un plateau 8×8 : déplacements et captures des pions blancs et noirs.
- Plusieurs modes de jeu :
  - `JeuHumain` : humain contre humain ;
  - `JeuIA` : humain contre IA ;
  - `JeuIAvsIA` : IA contre IA.
- IA **Minimax** avec élagage **alpha-bêta** et fonctions d'évaluation.
- Outils d'expérimentation : `ComparaisonEval` (comparaison de stratégies d'évaluation), `OptimisationEval` (optimisation des paramètres) et `MainTest` (tests techniques).

## Structure

```
Plateau.java / Case.java / Joueur.java / Gagnant.java  # Modèle du jeu
EtatJeu.java         # Règles, coups successeurs et IA Minimax / alpha-bêta
JeuHumain.java       # Mode humain vs humain
JeuIA.java           # Mode humain vs IA
JeuIAvsIA.java       # Mode IA vs IA
ComparaisonEval.java # Comparaison des stratégies
OptimisationEval.java# Optimisation des paramètres
MainTest.java        # Tests techniques
```

## Compiler et lancer

Prérequis : JDK 17 ou supérieur.

```bash
javac -encoding UTF-8 -d out *.java

java -cp out JeuHumain
java -cp out JeuIA
java -cp out JeuIAvsIA

# Comparaison de stratégies / optimisation / tests
java -cp out ComparaisonEval
java -cp out OptimisationEval
java -cp out MainTest
```

## Auteur

Projet universitaire — Licence Informatique, Université de Lorraine (FST Nancy), 2026.

## Licence

[MIT](LICENSE)
