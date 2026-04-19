# Test 4 – Dépendances Circulaires en C avec A.c et B.c

## Objectif

Ce test a pour but de vérifier la gestion des dépendances circulaires dans le système de build via le Bakefile.  
Dans ce scénario, la cible **A** dépend de la cible **B** et du fichier source `A.c`, tandis que la cible **B** dépend de la cible **A** et du fichier source `B.c`, créant ainsi une boucle de dépendance.

## Contenu du Test

- **A.c** : Fichier source en C qui affiche « Hello from A (C) ».
- **B.c** : Fichier source en C qui affiche « Hello from B (C) ».
- **Bakefile** : Définit les règles de compilation suivantes :
   - `A` : Compile `A.c` pour produire l'exécutable `A` et dépend de `B`.
   - `B` : Compile `B.c` pour produire l'exécutable `B` et dépend de `A`.
   - Cibles additionnelles :
      - **run** : Exécute l'exécutable `A`.
      - **clean** : Supprime les exécutables générés.

## Instructions

1. **Préparation**
   - Placez les fichiers `A.c`, `B.c` et le `Bakefile` dans un même répertoire (par exemple, `test_circular_C/`).
   - Assurez-vous que l'outil `bake.jar` est accessible depuis ce répertoire.

2. **Compilation**
   - Exécutez la commande suivante pour lancer la compilation :
     ```bash
     java -jar chemin/vers/bake.jar
     ```
   - Le système analysera le Bakefile, détectera la dépendance circulaire et compilera les cibles en suivant les règles définies.

3. **Vérification**
   - En mode débogage (option `-d`), vérifiez que la sortie indique la détection de la dépendance circulaire.
   - Assurez-vous que les exécutables `A` et `B` sont générés.

4. **Exécution et Nettoyage**
   - Pour exécuter le programme, lancez la cible `run` :
     ```bash
     java -jar chemin/vers/bake.jar run
     ```
     L'exécution doit afficher « Hello from A (C) ».
   - Pour supprimer les exécutables générés, lancez la cible `clean` :
     ```bash
     java -jar chemin/vers/bake.jar clean
     ```

## Résultat Attendu

- Un message de débogage indique la détection de la dépendance circulaire entre A et B.
- Les exécutables `A` et `B` sont créés.
- La commande `run` exécute `A` et affiche « Hello from A (C) ».
- La commande `clean` supprime les exécutables.
