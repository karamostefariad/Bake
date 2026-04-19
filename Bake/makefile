# Variables de compilation
JAVAC = javac
JAVA = java
SRC = $(wildcard src/bake/*.java)
BIN = bin
JAR = bake.jar
MAIN_CLASS = bake.Bake

all: $(BIN) $(SRC)
	$(JAVAC) -d $(BIN) -sourcepath src/bake $(SRC)

$(BIN):
	mkdir -p $(BIN)

jar: all
	@echo "Création de l'archive exécutable $(JAR)"
	cd $(BIN) && jar cfe ../$(JAR) $(MAIN_CLASS) *

# Simplification de la commande run grâce au jar
run: jar
ifndef TEST
	$(error Vous devez définir la variable TEST, par exemple: make run TEST=test/test1)
endif
	@echo "Exécution du test dans le dossier $(TEST)"
	cd $(TEST) && java -jar ../../$(JAR)

clean:
	rm -rf $(BIN) $(JAR)
	find test -type f -name "greet.txt" -delete
