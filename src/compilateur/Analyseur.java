package compilateur;

/**
 * Compilateur d'expressions arithmétiques : transforme l'interpréteur en
 * remplaçant chaque opération réellement exécutée par l'affichage
 * (println) de l'instruction correspondante, comme le ferait un vrai
 * compilateur générant du code pour une machine à pile.
 *
 * Trois instructions sont générées :
 * <ul>
 *   <li>{@code PUSH x} : empiler la valeur x</li>
 *   <li>{@code ADD} : additionner les deux valeurs au sommet de la pile</li>
 *   <li>{@code MUL} : multiplier les deux valeurs au sommet de la pile</li>
 * </ul>
 *
 * Aucune pile n'est réellement utilisée ici : les instructions générées
 * pourraient être exécutées plus tard par une machine virtuelle à pile
 * pour obtenir le résultat.
 */
public class Analyseur {

    private Source source;

    /**
     * Construit un compilateur pour la chaîne donnée.
     *
     * @param chaine l'expression à compiler
     */
    public Analyseur(String chaine) {
        this.source = new Source(chaine);
    }

    /**
     * Symbole S : compile une somme (génère les instructions
     * correspondantes).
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
            System.out.println("ADD");
        }
        return true;
    }

    /**
     * Symbole P : compile un produit (génère les instructions
     * correspondantes).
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
            System.out.println("MUL");
        }
        return true;
    }

    /**
     * Symbole T : compile un terme (chiffre ou somme parenthésée).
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
     * Symbole C : reconnaît un chiffre et génère l'instruction
     * {@code PUSH} correspondante.
     *
     * @return {@code true} si le caractère courant est un chiffre
     */
    public boolean chiffre() {
        char c = source.premier();
        if (c >= '0' && c <= '9') {
            System.out.println("PUSH " + c);
            source.suivant();
            return true;
        }
        return false;
    }

    /**
     * Lance la compilation complète de la chaîne : génère la suite
     * d'instructions correspondant à l'expression si elle est correcte,
     * ou affiche un message d'erreur sinon.
     */
    public void compilateur() {
        boolean correcte = somme() && source.premier() == ';';
        if (!correcte) {
            System.out.println("Erreur de syntaxe.");
        }
    }
}