package bake;

import java.util.*;

/**
 * Classe principale de l'outil Bake.
 * <p>
 * Ce programme lit un fichier de configuration (Bakefile) pour déterminer les règles de
 * construction et exécuter les commandes associées aux cibles. Il supporte le mode débogage via
 * l'option <code>-d</code>.
 * </p>
 * <p>
 * Exemple d'utilisation :
 * <pre>
 *   java -jar bake.jar -d [cible1] [cible2] ...
 * </pre>
 * </p>
 *
 * @author
 */
public class Bake {
    /**
     * Point d'entrée du programme.
     *
     * @param args les arguments de la ligne de commande. L'option <code>-d</code> active le mode débogage.
     */
    public static void main(String[] args) {
        boolean debug = false;
        List<String> targets = new ArrayList<>();
        int index = 0;

        // Activation du mode débogage avec -d
        if (args.length > 0 && args[0].equals("-d")) {
            debug = true;
            System.out.println("[DEBUG] Mode débogage activé.");
            index++;
        }

        // Récupération des cibles passées en argument
        for (; index < args.length; index++) {
            targets.add(args[index]);
        }

        // Utilisation du fichier de configuration Bakefile situé dans le répertoire courant
        String bakefileName = "Bakefile";
        if (debug) {
            System.out.println("[DEBUG] Lecture du fichier de configuration : " + bakefileName);
        }

        BuildConfig config = null;
        try {
            config = BakefileParser.parse(bakefileName, debug);
        } catch (Exception e) {
            System.err.println("Erreur lors de la lecture du Bakefile : " + e.getMessage());
            if (debug)
                e.printStackTrace();
            System.exit(1);
        }

        // Si aucune cible n'est fournie, utiliser la première cible non-phoney
        if (targets.isEmpty()) {
            boolean found = false;
            for (Rule rule : config.getRules()) {
                for (String target : rule.getTargets()) {
                    if (!target.equals(".PHONY")) {
                        targets.add(target);
                        found = true;
                        if (debug) {
                            System.out.println("[DEBUG] Aucune cible spécifiée, utilisation de la cible par défaut : " + target);
                        }
                        break;
                    }
                }
                if (found)
                    break;
            }
            if (targets.isEmpty()) {
                System.err.println("Aucune cible définie dans le Bakefile.");
                System.exit(1);
            }
        }

        // Exécution de la mise à jour des cibles
        Set<String> visited = new HashSet<>();
        boolean success = true;
        for (String target : targets) {
            if (debug) {
                System.out.println("[DEBUG] Début de la mise à jour de la cible : " + target);
            }
            boolean updated = Executor.updateTarget(target, config, debug, visited);
            if (debug) {
                System.out.println("[DEBUG] Résultat de la mise à jour de la cible '" + target + "' : " + (updated ? "Succès" : "Échec"));
            }
            if (!updated) {
                System.err.println("Échec de la mise à jour de la cible : " + target);
                success = false;
                break;
            }
        }
        if (!success)
            System.exit(1);
    }
}
