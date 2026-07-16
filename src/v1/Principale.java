package v1;

/**
 * Point d'entrée pour tester l'analyseur syntaxique (version 1).
 */
public class Principale {

    public static void main(String[] args) {
        // String chaine = "(2+3)*4;";
        String chaine = "2+3;";
        System.out.println("Analyse de : \"" + chaine + "\"");
        Analyseur analyseur = new Analyseur(chaine);
        analyseur.analyseur();
    }
}