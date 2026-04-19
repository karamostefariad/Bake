# Test 3 – Compilation avec source modifiée (Version C)

## Objectif

Vérifier que l'outil `bake.jar` détecte une modification du fichier source `prog.c` et relance la compilation pour mettre à jour l'exécutable `prog`.

## Contenu du Test

- **prog.c** : Fichier source en C modifié (par exemple, affichant "Hello, world! (version C - modifiée)").
- **prog** : Exécutable existant issu d'une compilation antérieure, avec un timestamp plus ancien que `prog.c`.
- **Bakefile** : Règle de compilation (similaire à celle de Test 1) incluant les cibles `clean` et `run`.

## Instructions

1. **Préparation**
   - Placez `prog.c` (version modifiée), l'ancien exécutable `prog` et le `Bakefile` dans le répertoire (par exemple, `test3_C/`).
   - Vérifiez que le timestamp de `prog.c` est postérieur à celui de `prog`.

2. **Compilation**
   - Exécutez :
     ```bash
     java -jar chemin/vers/bake.jar
     ```
   - Le système doit détecter la modification et exécuter la commande de recompilation.

3. **Vérification**
   - En mode débogage, la sortie doit indiquer que `prog` est obsolète et qu'une recompilation a été lancée.
   - Le fichier `prog` doit être mis à jour (nouveau timestamp).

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

- La recompilation de `prog.c` est déclenchée.
- La commande `run` affiche "Hello, world! (version C - modifiée)".
- La commande `clean` supprime le fichier `prog`.
