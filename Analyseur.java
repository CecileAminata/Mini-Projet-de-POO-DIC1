package v1;

/**
 * Analyseur syntaxique descendant pour la grammaire d'expressions
 * arithmétiques suivante :
 *
 * <pre>
 *   E -&gt; S ;
 *   S -&gt; P | P + S
 *   P -&gt; T | T * P
 *   T -&gt; C | ( S )
 *   C -&gt; 0 | 1 | ... | 9
 * </pre>
 *
 * Chaque méthode correspond à un symbole non terminal de la grammaire et
 * retourne {@code true} si la portion de chaîne analysée à partir de la
 * position courante respecte la règle associée, {@code false} sinon.
 */
public class Analyseur {

    private Source source;

    /**
     * Construit un analyseur pour la chaîne donnée.
     *
     * @param chaine l'expression à analyser
     */
    public Analyseur(String chaine) {
        this.source = new Source(chaine);
    }

    /**
     * Symbole E : une expression est une somme.
     *
     * @return {@code true} si une somme valide a été reconnue
     */
    public boolean expression() {
        return somme();
    }

    /**
     * Symbole S : une somme est un produit, éventuellement suivi de
     * "+ somme".
     *
     * @return {@code true} si une somme valide a été reconnue
     */
    public boolean somme() {
        if (!produit()) {
            return false;
        }
        if (source.premier() == '+') {
            source.suivant();
            return somme();
        }
        return true;
    }

    /**
     * Symbole P : un produit est un terme, éventuellement suivi de
     * "* produit".
     *
     * @return {@code true} si un produit valide a été reconnu
     */
    public boolean produit() {
        if (!terme()) {
            return false;
        }
        if (source.premier() == '*') {
            source.suivant();
            return produit();
        }
        return true;
    }

    /**
     * Symbole T : un terme est soit un chiffre, soit une somme
     * parenthésée.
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
     * Symbole C : un chiffre est un caractère compris entre '0' et '9'.
     *
     * @return {@code true} si le caractère courant est un chiffre
     */
    public boolean chiffre() {
        char c = source.premier();
        if (c >= '0' && c <= '9') {
            source.suivant();
            return true;
        }
        return false;
    }

    /**
     * Lance l'analyse complète de la chaîne : appelle {@link #expression()}
     * puis vérifie la présence du point-virgule final, et affiche un
     * message indiquant si l'expression est syntaxiquement correcte.
     *
     * @return {@code true} si l'expression est correcte, {@code false} sinon
     */
    public boolean analyseur() {
        boolean correcte = expression() && source.premier() == ';';
        if (correcte) {
            System.out.println("Expression correcte.");
        } else {
            System.out.println("Erreur de syntaxe.");
        }
        return correcte;
    }
}