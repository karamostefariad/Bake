package bake;

import java.util.*;

/**
 * Représente une règle de construction dans le Bakefile.
 * <p>
 * Une règle contient une ou plusieurs cibles, une liste de dépendances et une liste de recettes (commandes à exécuter
 * pour générer la cible).
 * </p>
 */
public class Rule {
    private List<String> targets;
    private List<String> dependencies;
    private List<String> recipes;

    /**
     * Constructeur de la règle.
     *
     * @param targets      la liste des cibles de la règle.
     * @param dependencies la liste des dépendances de la règle.
     * @param recipes      la liste des recettes (commandes) associées à la règle.
     */
    public Rule(List<String> targets, List<String> dependencies, List<String> recipes) {
        this.targets = targets;
        this.dependencies = dependencies;
        this.recipes = recipes;
    }

    /**
     * Retourne la liste des cibles de la règle.
     *
     * @return la liste des cibles.
     */
    public List<String> getTargets() {
        return targets;
    }

    /**
     * Retourne la liste des dépendances de la règle.
     *
     * @return la liste des dépendances.
     */
    public List<String> getDependencies() {
        return dependencies;
    }

    /**
     * Retourne la liste des recettes (commandes) associées à la règle.
     *
     * @return la liste des recettes.
     */
    public List<String> getRecipes() {
        return recipes;
    }
}
