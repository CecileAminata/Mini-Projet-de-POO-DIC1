package v2;

/**
 * Analyseur syntaxique descendant, version 2.
 *
 * Différences avec la V1 :
 * <ul>
 *   <li>La méthode {@code analyseur()} appelle directement {@link #somme()}
 *       au lieu de passer par une méthode {@code expression()}, qui ne
 *       faisait qu'appeler {@code somme()} sans ajouter de vérification
 *       supplémentaire.</li>
 *   <li>La classe {@link Source} gère désormais le débordement de la
 *       chaîne, ce qui évite une {@link StringIndexOutOfBoundsException}
 *       lorsqu'on analyse une expression sans point-virgule final.</li>
 * </ul>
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
     * Lance l'analyse complète de la chaîne : appelle directement
     * {@link #somme()} puis vérifie la présence du point-virgule final.
     * Grâce à la gestion du débordement dans {@link Source}, une chaîne
     * sans point-virgule final est correctement rejetée au lieu de
     * provoquer une exception.
     *
     * @return {@code true} si l'expression est correcte, {@code false} sinon
     */
    public boolean analyseur() {
        boolean correcte = somme() && source.premier() == ';';
        if (correcte) {
            System.out.println("Expression correcte.");
        } else {
            System.out.println("Erreur de syntaxe.");
        }
        return correcte;
    }
}