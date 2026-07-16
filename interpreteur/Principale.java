package interpreteur;

/**
 * Point d'entrée pour tester l'interpréteur d'expressions arithmétiques.
 */
public class Principale {

    public static void main(String[] args) {
        essai("2+3;");
        essai("2+3*4;");
        essai("(2+3)*4;");
    }

    private static void essai(String chaine) {
        System.out.println("Analyse de : \"" + chaine + "\"");
        Analyseur analyseur = new Analyseur(chaine);
        analyseur.interpreteur();
        System.out.println();
    }
}