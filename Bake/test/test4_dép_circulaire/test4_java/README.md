# Test 4 – Dépendances Circulaires en Java avec A.java et B.java

## Objectif

Ce test a pour objectif de vérifier la gestion des dépendances circulaires dans le système de build via le Bakefile.  
Dans ce scénario, la cible **A** (représentée par `A.class`) dépend de la cible **B** et du fichier source `A.java`, tandis que la cible **B** (représentée par `B.class`) dépend de la cible **A** et du fichier source `B.java`, créant ainsi une boucle de dépendance.

## Contenu du Test

- **A.java** : Fichier source Java qui affiche « Hello from A (Java) ».
- **B.java** : Fichier source Java qui affiche « Hello from B (Java) ».
- **Bakefile** : Définit les règles de compilation suivantes :
 - `A.class` : Compile `A.java` pour produire `A.class` et dépend de `B`.
 - `B.class` : Compile `B.java` pour produire `B.class` et dépend de `A`.
 - Cibles additionnelles :
  - **run** : Exécute la classe `A` (via `java A`).
  - **clean** : Supprime les fichiers compilés générés.

## Instructions

1. **Préparation**
 - Placez les fichiers `A.java`, `B.java` et le `Bakefile` dans un même répertoire (par exemple, `test_circular_Java/`).
 - Assurez-vous que l'outil `bake.jar` est accessible depuis ce répertoire.

2. **Compilation**
 - Exécutez la commande suivante pour lancer la compilation :
   ```bash
   java -jar chemin/vers/bake.jar
   ```
 - Le système analysera le Bakefile, détectera la dépendance circulaire et compilera les cibles en suivant les règles définies.

3. **Vérification**
 - En mode débogage (option `-d`), vérifiez que la sortie indique la détection de la dépendance circulaire.
 - Vérifiez que les fichiers compilés `A.class` et `B.class` sont générés.

4. **Exécution et Nettoyage**
 - Pour exécuter l'application, lancez la cible `run` :
   ```bash
   java -jar chemin/vers/bake.jar run
   ```
   L'exécution doit afficher « Hello from A (Java) ».
 - Pour supprimer les fichiers compilés, lancez la cible `clean` :
   ```bash
   java -jar chemin/vers/bake.jar clean
   ```

## Résultat Attendu

- Les messages de débogage indiquent que la dépendance circulaire entre A et B a été détectée.
- Les fichiers compilés `A.class` et `B.class` sont créés.
- La commande `run` exécute la classe `A` et affiche « Hello from A (Java) ».
- La commande `clean` supprime les fichiers compilés.
