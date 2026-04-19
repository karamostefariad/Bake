# Test 1 – Compilation depuis rien (Version C)

## Objectif

Vérifier que l'outil `bake.jar` compile correctement un programme C à partir d'un état vierge (aucun fichier compilé existant).

## Contenu du Test

- **prog.c** : Fichier source en C qui affiche "Hello, world! (version C)".
- **Bakefile** : Contient la règle de compilation qui génère l'exécutable `prog`.  
  La recette inclut également les cibles additionnelles :
  - **clean** : Supprime le fichier généré.
  - **run** : Exécute l'exécutable.

## Instructions

1. **Préparation**
  - Placez les fichiers `prog.c` et `Bakefile` dans le répertoire de test (par exemple, `test1_C/`).
  - Assurez-vous qu'aucun fichier nommé `prog` n'existe dans ce répertoire.

2. **Compilation**
  - Exécutez la commande :
    ```bash
    java -jar chemin/vers/bake.jar
    ```
  - La commande lance la règle définie dans le Bakefile pour compiler `prog.c` et créer l'exécutable `prog`.

3. **Vérification**
  - Vérifiez que la sortie affiche le message :  
    `"Compilation de prog.c en prog (version C)..."`.
  - Vérifiez que le fichier `prog` a bien été créé.

4. **Exécution et Nettoyage**
  - Pour lancer le programme, utilisez :
    ```bash
    java -jar chemin/vers/bake.jar run
    ```
  - Pour nettoyer (supprimer l'exécutable), utilisez :
    ```bash
    java -jar chemin/vers/bake.jar clean
    ```

## Résultat Attendu

- L'exécutable `prog` est créé.
- La commande `run` affiche "Hello, world! (version C)".
- La commande `clean` supprime l'exécutable.
