package bake;

import java.io.*;
import java.util.*;
import java.util.regex.*;

/**
 * Cette classe est responsable de l'analyse et de l'interprétation du fichier de configuration Bakefile.
 * <p>
 * Elle lit le fichier, effectue les substitutions de variables et construit une instance de BuildConfig
 * contenant l'ensemble des règles définies dans le fichier.
 * </p>
 */
public class BakefileParser {
    /**
     * Expression régulière pour une affectation de variable : variable = valeur.
     */
    private static final Pattern VAR_PATTERN = Pattern.compile("^([^=\\s]+)\\s*=\\s*(.*)$");

    /**
     * Expression régulière pour une ligne de règle : cibles : dépendances.
     */
    private static final Pattern RULE_PATTERN = Pattern.compile("^(.*?)\\s*:\\s*(.*)$");

    /**
     * Expression pour la substitution de variable sous la forme $(VAR) ou ${VAR}.
     */
    private static final Pattern VAR_REF_PATTERN = Pattern.compile("\\$(?:\\((\\w+)\\)|\\{(\\w+)\\})");

    /**
     * Analyse le fichier de configuration Bakefile et retourne une configuration de build.
     *
     * @param filename le nom du fichier Bakefile à analyser.
     * @param debug    mode débogage activé si <code>true</code>.
     * @return une instance de BuildConfig contenant les règles de construction.
     * @throws IOException en cas d'erreur de lecture du fichier.
     */
    public static BuildConfig parse(String filename, boolean debug) throws IOException {
        BuildConfig config = new BuildConfig();
        Map<String, String> variables = new HashMap<>();

        BufferedReader br = new BufferedReader(new FileReader(filename));
        String line;
        StringBuilder currentLine = new StringBuilder();
        List<String> allLines = new ArrayList<>();

        // Gestion des retours à la ligne échappés (ligne se terminant par \)
        while ((line = br.readLine()) != null) {
            if (line.endsWith("\\")) {
                currentLine.append(line.substring(0, line.length() - 1));
            } else {
                currentLine.append(line);
                allLines.add(currentLine.toString());
                currentLine.setLength(0);
            }
        }
        br.close();

        int i = 0;
        while (i < allLines.size()) {
            String current = allLines.get(i).trim();
            i++;
            if (current.isEmpty() || current.startsWith("#")) {
                continue;
            }
            // Traitement d'une affectation de variable
            Matcher varMatcher = VAR_PATTERN.matcher(current);
            if (varMatcher.matches()) {
                String varName = varMatcher.group(1);
                String varValue = varMatcher.group(2);
                // Substitution éventuelle des variables déjà définies
                varValue = substituteVariables(varValue, variables);
                variables.put(varName, varValue);
                continue;
            }
            // Traitement d'une règle (ligne avec ':')
            Matcher ruleMatcher = RULE_PATTERN.matcher(current);
            if (ruleMatcher.matches()) {
                String targetsPart = substituteVariables(ruleMatcher.group(1).trim(), variables);
                String depsPart = substituteVariables(ruleMatcher.group(2).trim(), variables);

                List<String> targets = new ArrayList<>(Arrays.asList(targetsPart.split("\\s+")));
                List<String> dependencies = new ArrayList<>();
                if (!depsPart.isEmpty()) {
                    dependencies = new ArrayList<>(Arrays.asList(depsPart.split("\\s+")));
                }
                List<String> recipes = new ArrayList<>();
                // Lecture des lignes de recette (commençant par une tabulation)
                while (i < allLines.size() && allLines.get(i).startsWith("\t")) {
                    String recipeLine = allLines.get(i).substring(1); // suppression de la tabulation
                    // Supprimer le caractère '@' s'il est présent au début de la ligne
                    if (recipeLine.startsWith("@")) {
                        recipeLine = recipeLine.substring(1);
                    }
                    recipeLine = substituteVariables(recipeLine, variables);
                    recipes.add(recipeLine);
                    i++;
                }

                // Si la règle est ".PHONY", les dépendances sont des cibles phony
                if (targets.size() == 1 && targets.get(0).equals(".PHONY")) {
                    for (String phony : dependencies) {
                        config.addPhonyTarget(phony);
                    }
                } else {
                    Rule rule = new Rule(targets, dependencies, recipes);
                    config.addRule(rule);
                }
            }
        }
        return config;
    }

    /**
     * Remplace les références de variables dans le texte par leur valeur.
     * <p>
     * Les variables peuvent être référencées sous la forme <code>$(VAR)</code> ou <code>${VAR}</code>.
     * </p>
     *
     * @param text      le texte contenant des références de variables.
     * @param variables la table des variables et de leurs valeurs.
     * @return le texte avec les variables remplacées par leurs valeurs.
     */
    private static String substituteVariables(String text, Map<String, String> variables) {
        Matcher matcher = VAR_REF_PATTERN.matcher(text);
        StringBuffer sb = new StringBuffer();
        while (matcher.find()) {
            // Récupération du nom de variable depuis le groupe 1 (pour $(VAR)) ou groupe 2 (pour ${VAR})
            String varName = matcher.group(1) != null ? matcher.group(1) : matcher.group(2);
            String value = variables.getOrDefault(varName, "");
            matcher.appendReplacement(sb, Matcher.quoteReplacement(value));
        }
        matcher.appendTail(sb);
        return sb.toString();
    }
}
