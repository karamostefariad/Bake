# Test 1 – Compilation depuis rien (Version Java)

## Objectif

Vérifier que l'outil `bake.jar` compile correctement un programme Java lorsque le fichier compilé (`Main.class`) n'existe pas.

## Contenu du Test

- **Main.java** : Fichier source Java qui affiche "Hello, world! (version Java)".
- **Bakefile** : Contient la règle de compilation qui génère `Main.class`, ainsi que :
  - **clean** : Supprime le fichier compilé.
  - **run** : Exécute le programme via `java Main`.

## Instructions

1. **Préparation**
  - Placez `Main.java` et le `Bakefile` dans un répertoire (par exemple, `test1_Java/`).
  - Vérifiez que le fichier `Main.class` n'existe pas dans le répertoire.

2. **Compilation**
  - Exécutez la commande :
    ```bash
    java -jar chemin/vers/bake.jar
    ```
  - Le système compile `Main.java` pour produire `Main.class`.

3. **Vérification**
  - La sortie doit afficher :  
    `"Compilation de Main.java en Main.class (version Java)..."`.
  - Assurez-vous que `Main.class` a été généré.

4. **Exécution et Nettoyage**
  - Pour lancer le programme, utilisez :
    ```bash
    java -jar chemin/vers/bake.jar run
    ```
  - Pour supprimer le fichier compilé, utilisez :
    ```bash
    java -jar chemin/vers/bake.jar clean
    ```

## Résultat Attendu

- Le fichier `Main.class` est généré.
- La commande `run` affiche "Hello, world! (version Java)".
- La commande `clean` supprime `Main.class`.
