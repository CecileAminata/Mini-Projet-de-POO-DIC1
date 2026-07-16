package v1;

/**
 * Représente la chaîne de caractères à analyser, ainsi que la position
 * (index) du caractère courant dans cette chaîne.
 *
 * Cette première version ne gère pas le débordement de la chaîne : lire
 * au-delà de la fin provoquera une {@link StringIndexOutOfBoundsException}.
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
     *
     * @return le caractère à la position courante
     */
    public char premier() {
        return chaine.charAt(indice);
    }

    /**
     * Avance le pointeur d'un caractère.
     */
    public void suivant() {
        indice++;
    }

}