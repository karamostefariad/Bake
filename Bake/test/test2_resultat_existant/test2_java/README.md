# Test 2 – Compilation où le résultat existe déjà (Version Java)

## Objectif

Vérifier que l'outil `bake.jar` ne recompile pas le programme Java si le fichier compilé `Main.class` existe déjà et est à jour par rapport à `Main.java`.

## Contenu du Test

- **Main.java** : Fichier source Java.
- **Main.class** : Fichier compilé existant, avec un timestamp postérieur à `Main.java`.
- **Bakefile** : Règle de compilation identique à Test 1, incluant les cibles `clean` et `run`.

## Instructions

1. **Préparation**
   - Placez `Main.java`, `Main.class` et le `Bakefile` dans le répertoire (par exemple, `test2_Java/`).
   - Assurez-vous que `Main.class` a un timestamp plus récent que `Main.java` (utilisez par exemple `touch -r Main.java Main.class`).

2. **Compilation**
   - Exécutez :
     ```bash
     java -jar chemin/vers/bake.jar
     ```
   - Le système doit constater que `Main.class` est à jour et ne pas lancer de recompilation.

3. **Vérification**
   - En mode débogage (`-d`), aucun message de compilation ne doit s'afficher.
   - Le fichier `Main.class` reste inchangé.

4. **Exécution et Nettoyage**
   - Pour lancer l'application, utilisez :
     ```bash
     java -jar chemin/vers/bake.jar run
     ```
   - Pour nettoyer, utilisez :
     ```bash
     java -jar chemin/vers/bake.jar clean
     ```

## Résultat Attendu

- Aucun recompilateur n'est lancé.
- La commande `run` exécute `Main` et affiche "Hello, world! (version Java)".
- La commande `clean` supprime `Main.class`.
