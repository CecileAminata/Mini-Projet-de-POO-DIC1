package v2;

/**
 * Représente la chaîne de caractères à analyser, ainsi que la position
 * (index) du caractère courant dans cette chaîne.
 *
 * Contrairement à la V1, cette version gère le débordement : lire au-delà
 * de la fin de la chaîne ne provoque plus d'exception, mais retourne un
 * caractère sentinelle et fait remonter une information d'erreur via
 * {@link #enDebordement()}.
 */
public class Source {

    private String chaine;
    private int indice;

    /**
     * Construit une source à partir de la chaîne à analyser.
     *
     * @param chaine la chaîne de caractères à analyser
     */
    public Source(String chaine) {
        this.chaine = chaine;
        this.indice = 0;
    }

    /**
     * Retourne le caractère courant, sans avancer le pointeur.
     * Si la fin de la chaîne est dépassée, retourne un caractère
     * sentinelle ('\0') au lieu de lever une exception.
     *
     * @return le caractère à la position courante, ou '\0' en cas de
     *         débordement
     */
    public char premier() {
        if (enDebordement()) {
            return '\0';
        }
        return chaine.charAt(indice);
    }

    /**
     * Avance le pointeur d'un caractère, si possible.
     */
    public void suivant() {
        if (!enDebordement()) {
            indice++;
        }
    }

    /**
     * Indique si le pointeur a dépassé la fin de la chaîne à analyser.
     *
     * @return {@code true} si toute la chaîne a déjà été consommée
     */
    public boolean enDebordement() {
        return indice >= chaine.length();
    }
}