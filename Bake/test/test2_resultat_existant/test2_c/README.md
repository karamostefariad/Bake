# Test 2 – Compilation où le résultat existe déjà (Version C)

## Objectif

S'assurer que l'outil `bake.jar` ne recompile pas le programme C si l'exécutable `prog` existe déjà et est à jour par rapport à `prog.c`.

## Contenu du Test

- **prog.c** : Fichier source en C.
- **prog** : Exécutable déjà existant et dont le timestamp est postérieur à celui de `prog.c`.
- **Bakefile** : Règle de compilation identique à Test 1, avec les cibles `clean` et `run`.

## Instructions

1. **Préparation**
   - Placez `prog.c`, le fichier `prog` existant et le `Bakefile` dans le répertoire (par exemple, `test2_C/`).
   - Assurez-vous que `prog` a un timestamp plus récent que `prog.c` (par exemple, en utilisant `touch -r prog.c prog`).

2. **Compilation**
   - Exécutez :
     ```bash
     java -jar chemin/vers/bake.jar
     ```
   - Le système doit vérifier que `prog` est à jour et ne pas relancer la compilation.

3. **Vérification**
   - En mode normal (ou avec l'option `-d` pour débogage), aucun message de recompilation ne doit apparaître.
   - Le fichier `prog` reste inchangé.

4. **Exécution et Nettoyage**
   - Pour exécuter le programme, utilisez :
     ```bash
     java -jar chemin/vers/bake.jar run
     ```
   - Pour nettoyer, utilisez :
     ```bash
     java -jar chemin/vers/bake.jar clean
     ```

## Résultat Attendu

- Aucune recompilation n'est effectuée.
- La commande `run` exécute l'exécutable existant et affiche "Hello, world! (version C)".
- La commande `clean` supprime le fichier `prog`.
