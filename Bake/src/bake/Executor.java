package bake;

import java.io.*;
import java.util.*;

/**
 * Cette classe est responsable de l'exécution des commandes associées aux cibles.
 * <p>
 * Elle vérifie notamment les timestamps des fichiers pour déterminer s'il faut exécuter les recettes,
 * gère les erreurs et interprète le préfixe '-' qui indique que les erreurs d'une commande doivent être ignorées.
 * </p>
 */
public class Executor {
    /**
     * Met à jour la cible spécifiée en exécutant les recettes associées si nécessaire.
     * <p>
     * La méthode gère les dépendances et vérifie si le fichier cible doit être régénéré.
     * </p>
     *
     * @param target  la cible à mettre à jour.
     * @param config  la configuration de build contenant les règles.
     * @param debug   mode débogage activé si <code>true</code>.
     * @param visited ensemble des cibles déjà visitées pour éviter les dépendances circulaires.
     * @return <code>true</code> si la mise à jour s'est déroulée avec succès, <code>false</code> sinon.
     */
    public static boolean updateTarget(String target, BuildConfig config, boolean debug, Set<String> visited) {
        // Gestion des dépendances circulaires
        if (visited.contains(target)) {
            if (debug) {
                System.out.println("[DEBUG] Dépendance circulaire détectée pour : " + target + " - Ignorée.");
            }
            return true;
        }
        visited.add(target);

        if (debug) {
            System.out.println("[DEBUG] Mise à jour de la cible : " + target);
        }

        // Récupération de la règle associée, le cas échéant
        Rule rule = config.getRuleForTarget(target);

        // Récupération du timestamp de la cible
        long targetTime = getFileTimestamp(target);
        if (debug) {
            if (targetTime == 0) {
                System.out.println("[DEBUG] Le fichier cible '" + target + "' n'existe pas (timestamp = 0).");
            } else {
                System.out.println("[DEBUG] Timestamp de la cible '" + target + "' : " + targetTime);
            }
        }
        boolean needUpdate = (targetTime == 0); // S'il n'existe pas, il faut le générer

        if (rule != null) {
            for (String dep : rule.getDependencies()) {
                // Mise à jour récursive de la dépendance si une règle est associée
                Rule depRule = config.getRuleForTarget(dep);
                if (depRule != null) {
                    if (!updateTarget(dep, config, debug, visited)) {
                        return false;
                    }
                }
                long depTime = getFileTimestamp(dep);
                if (debug) {
                    System.out.println("[DEBUG] Comparaison : cible '" + target + "' (timestamp: " + targetTime +
                            ") vs dépendance '" + dep + "' (timestamp: " + depTime + ")");
                    if (depTime == 0) {
                        System.out.println("[DEBUG] La dépendance '" + dep + "' n'existe pas.");
                    } else if (depTime > targetTime) {
                        System.out.println("[DEBUG] La dépendance '" + dep + "' est plus récente que la cible '" + target + "'. Mise à jour nécessaire.");
                    } else {
                        System.out.println("[DEBUG] La dépendance '" + dep + "' n'est pas plus récente que la cible '" + target + "'.");
                    }
                }
                if (depTime > targetTime) {
                    needUpdate = true;
                }
            }
        }

        // Si la cible est déclarée phony, on doit toujours exécuter la recette
        if (config.isPhony(target)) {
            needUpdate = true;
            if (debug) {
                System.out.println("[DEBUG] La cible '" + target + "' est phony, donc elle sera toujours mise à jour.");
            }
        }

        // Exécution de la recette si nécessaire
        if (needUpdate && rule != null) {
            if (debug) {
                System.out.println("[DEBUG] La cible '" + target + "' est obsolète ou absente. Regénération en cours...");
            }
            for (String cmd : rule.getRecipes()) {
                if (debug) {
                    System.out.println("[DEBUG] Exécution de la commande : " + cmd);
                }
                boolean ignoreErrors = false;
                String actualCmd = cmd;
                // Si la commande commence par '-', ignorer les erreurs et retirer le tiret
                if (actualCmd.startsWith("-")) {
                    ignoreErrors = true;
                    actualCmd = actualCmd.substring(1).trim();
                }
                try {
                    ProcessBuilder pb = new ProcessBuilder("bash", "-c", actualCmd);
                    // Assurer que /bin figure dans PATH afin que bash trouve toutes les commandes
                    Map<String, String> env = pb.environment();
                    String path = env.get("PATH");
                    if (path == null || path.isEmpty()) {
                        env.put("PATH", "/bin");
                    } else if (!path.contains("/bin")) {
                        env.put("PATH", "/bin:" + path);
                    }
                    pb.inheritIO();
                    Process process = pb.start();
                    int exitCode = process.waitFor();
                    if (exitCode != 0 && !ignoreErrors) {
                        System.err.println("La commande a échoué : " + cmd);
                        return false;
                    }
                } catch (IOException | InterruptedException e) {
                    System.err.println("Erreur lors de l'exécution de la commande : " + cmd);
                    if (!ignoreErrors) {
                        return false;
                    }
                }
            }
        } else {
            if (debug) {
                System.out.println("[DEBUG] La cible '" + target + "' est à jour. Aucune régénération nécessaire.");
            }
        }
        visited.remove(target);
        return true;
    }

    /**
     * Récupère le timestamp de modification du fichier spécifié.
     *
     * @param filename le nom du fichier.
     * @return le timestamp de modification du fichier, ou 0 si le fichier n'existe pas.
     */
    private static long getFileTimestamp(String filename) {
        File f = new File(filename);
        if (f.exists()) {
            return f.lastModified();
        }
        return 0;
    }
}
