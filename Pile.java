package interpreteur;

/**
 * Interpréteur d'expressions arithmétiques : transforme l'analyseur
 * syntaxique de la V2 pour qu'il calcule directement la valeur de
 * l'expression, à l'aide d'une {@link Pile}.
 *
 * Principe : chaque fois qu'un chiffre est reconnu, sa valeur est
 * empilée. Chaque fois qu'un opérateur ('+' ou '*') est reconnu après
 * son opérande droit, les deux valeurs au sommet de la pile sont
 * dépilées, combinées par l'opération correspondante, et le résultat
 * est réempilé. À la fin d'une analyse réussie, le résultat final se
 * trouve seul au sommet de la pile.
 */
public class Analyseur {

    private Source source;
    private Pile pile;

    /**
     * Construit un interpréteur pour la chaîne donnée.
     *
     * @param chaine l'expression à analyser et évaluer
     */
    public Analyseur(String chaine) {
        this.source = new Source(chaine);
        this.pile = new Pile(100);
    }

    /**
     * Symbole S : analyse une somme et empile son résultat.
     *
     * @return {@code true} si une somme valide a été reconnue
     */
    public boolean somme() {
        if (!produit()) {
            return false;
        }
        if (source.premier() == '+') {
            source.suivant();
            if (!somme()) {
                return false;
            }
            int b = pile.depiler();
            int a = pile.depiler();
            pile.empiler(a + b);
        }
        return true;
    }

    /**
     * Symbole P : analyse un produit et empile son résultat.
     *
     * @return {@code true} si un produit valide a été reconnu
     */
    public boolean produit() {
        if (!terme()) {
            return false;
        }
        if (source.premier() == '*') {
            source.suivant();
            if (!produit()) {
                return false;
            }
            int b = pile.depiler();
            int a = pile.depiler();
            pile.empiler(a * b);
        }
        return true;
    }

    /**
     * Symbole T : analyse un terme (chiffre ou somme parenthésée).
     *
     * @return {@code true} si un terme valide a été reconnu
     */
    public boolean terme() {
        if (source.premier() == '(') {
            source.suivant();
            if (!somme()) {
                return false;
            }
            if (source.premier() != ')') {
                return false;
            }
            source.suivant();
            return true;
        }
        return chiffre();
    }

    /**
     * Symbole C : reconnaît un chiffre et empile sa valeur numérique.
     *
     * @return {@code true} si le caractère courant est un chiffre
     */
    public boolean chiffre() {
        char c = source.premier();
        if (c >= '0' && c <= '9') {
            pile.empiler(c - '0');
            source.suivant();
            return true;
        }
        return false;
    }

    /**
     * Lance l'interprétation complète de la chaîne : analyse l'expression,
     * vérifie le point-virgule final, et affiche le résultat calculé (au
     * sommet de la pile) si l'expression est correcte, ou un message
     * d'erreur sinon.
     */
    public void interpreteur() {
        boolean correcte = somme() && source.premier() == ';';
        if (correcte) {
            System.out.println("Résultat : " + pile.depiler());
        } else {
            System.out.println("Erreur de syntaxe.");
        }
    }
}