package interpreteur;

/**
 * Pile d'entiers simple, utilisée par l'{@link Analyseur} pour calculer
 * la valeur d'une expression arithmétique au fur et à mesure de
 * l'analyse syntaxique, sans construire d'arbre explicite.
 *
 * Chaque valeur reconnue (chiffre) est empilée ; chaque opérateur
 * rencontré dépile les deux valeurs du sommet, effectue le calcul, et
 * réempile le résultat.
 */
public class Pile {

    private int[] elements;
    private int sommet;

    /**
     * Construit une pile pouvant contenir au maximum {@code taille}
     * éléments.
     *
     * @param taille la capacité maximale de la pile
     */
    public Pile(int taille) {
        elements = new int[taille];
        sommet = -1;
    }

    /**
     * Empile une valeur au sommet de la pile.
     *
     * @param valeur la valeur à empiler
     */
    public void empiler(int valeur) {
        sommet++;
        elements[sommet] = valeur;
    }

    /**
     * Retire et retourne la valeur au sommet de la pile.
     *
     * @return la valeur qui se trouvait au sommet de la pile
     */
    public int depiler() {
        int valeur = elements[sommet];
        sommet--;
        return valeur;
    }
}