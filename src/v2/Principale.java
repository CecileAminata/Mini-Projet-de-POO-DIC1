package v2;

/**
 * Point d'entrée pour tester l'analyseur syntaxique (version 2).
 * Reproduit les essais demandés dans l'énoncé.
 */
public class Principale {

    public static void main(String[] args) {
        essai("2+3;");
        essai("2+3$4;");
        essai("2+3");
    }

    /**
     * Lance plusieurs tests de l'analyseur syntaxique version 2.
     */
    private static void essai(String chaine) {
        System.out.println("Analyse de : \"" + chaine + "\"");
        Analyseur analyseur = new Analyseur(chaine);
        analyseur.analyseur();
        System.out.println();
    }
}