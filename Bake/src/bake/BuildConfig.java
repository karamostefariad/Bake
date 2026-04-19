package bake;

import java.util.*;

/**
 * Classe représentant la configuration de build.
 * <p>
 * Elle contient l'ensemble des règles (cibles, dépendances, recettes) ainsi que la liste
 * des cibles déclarées comme phony.
 * </p>
 */
public class BuildConfig {
    private List<Rule> rules;
    private Set<String> phonyTargets;

    /**
     * Constructeur de BuildConfig.
     * <p>
     * Initialise les listes des règles et des cibles phony.
     * </p>
     */
    public BuildConfig() {
        rules = new ArrayList<>();
        phonyTargets = new HashSet<>();
    }

    /**
     * Ajoute une règle à la configuration.
     *
     * @param rule la règle à ajouter.
     */
    public void addRule(Rule rule) {
        rules.add(rule);
    }

    /**
     * Retourne la liste des règles définies dans la configuration.
     *
     * @return une liste de <code>Rule</code>.
     */
    public List<Rule> getRules() {
        return rules;
    }

    /**
     * Ajoute une cible phony à la configuration.
     *
     * @param target le nom de la cible phony.
     */
    public void addPhonyTarget(String target) {
        phonyTargets.add(target);
    }

    /**
     * Vérifie si une cible est déclarée phony.
     *
     * @param target le nom de la cible à vérifier.
     * @return <code>true</code> si la cible est phony, <code>false</code> sinon.
     */
    public boolean isPhony(String target) {
        return phonyTargets.contains(target);
    }

    /**
     * Retourne la règle associée à une cible donnée, si elle existe.
     *
     * @param target le nom de la cible.
     * @return la règle correspondante ou <code>null</code> si aucune règle n'est trouvée.
     */
    public Rule getRuleForTarget(String target) {
        for (Rule rule : rules) {
            if (rule.getTargets().contains(target)) {
                return rule;
            }
        }
        return null;
    }
}
