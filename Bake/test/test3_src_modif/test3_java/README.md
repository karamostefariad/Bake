# Test 3 – Compilation avec source modifiée (Version Java)

## Objectif

Vérifier que l'outil `bake.jar` relance la compilation du programme Java lorsque le fichier source `Main.java` a été modifié par rapport à `Main.class`.

## Contenu du Test

- **Main.java** : Fichier source Java modifié (par exemple, affichant "Hello, world! (version Java - modifiée)").
- **Main.class** : Fichier compilé existant avec un timestamp plus ancien que `Main.java`.
- **Bakefile** : Règle de compilation (similaire à celle de Test 1) incluant les cibles `clean` et `run`.

## Instructions

1. **Préparation**
    - Placez `Main.java` (version modifiée), `Main.class` existant et le `Bakefile` dans un répertoire (par exemple, `test3_Java/`).
    - Assurez-vous que le timestamp de `Main.java` est postérieur à celui de `Main.class`.

2. **Compilation**
    - Exécutez :
      ```bash
      java -jar chemin/vers/bake.jar
      ```
    - Le système doit détecter que `Main.java` a été modifié et relancer la compilation.

3. **Vérification**
    - En mode débogage, vérifiez que la recompilation de `Main.java` est indiquée.
    - Confirmez que `Main.class` a été mis à jour.

4. **Exécution et Nettoyage**
    - Pour exécuter, utilisez :
      ```bash
      java -jar chemin/vers/bake.jar run
      ```
    - Pour nettoyer, utilisez :
      ```bash
      java -jar chemin/vers/bake.jar clean
      ```

## Résultat Attendu

- La recompilation de `Main.java` est déclenchée.
- La commande `run` exécute `Main` et affiche "Hello, world! (version Java - modifiée)".
- La commande `clean` supprime `Main.class`.
