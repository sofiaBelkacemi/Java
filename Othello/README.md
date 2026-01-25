Noms des etudiants réalisant ce tp: Sofia Belkacemi

## sujet du tp5:

Réalisation du programme du jeu d'Othello

- Ce tp contient 3 paquetages (io,othello et othello.util) , 3 classes de test , 11 classes  et 1 classe main

### paquetage othello.util :

contient:

- Color.java
- Player.java
- Pawn.java
- Position.java
- Directions.java

### paquetage othello:

contient :

- util (le paquetage précédant)
- Board.java
- OthelloGame.java
- GameMain.java
- InvalidPositionException.java

## où se positionner :

*toujours se positionner dans le fichier tp5*

## Documentation :

\_  Pour générer la documentation du paquetage othello:
`javadoc -sourcepath src -subpackages othello -d docs`

## les classes :

### les classes du paquetage othello.util :

\-pour compiler les classes du paquetage othello.util :
`javac -sourcepath src src/othello/util/*.java -d classes `

### les classes du paquetage othello :

\-pour compiler les  classes du paquetage othello :  
`javac -sourcepath src src/othello/*.java -d classes`

### classes de test :

\- pour compiler toutes les classes de test :
`javac -classpath junit-console.jar:classes test/othello/*.java`

\- pour exécuter tous les tests des classes :
`java -jar junit-console.jar -classpath test:classes -scan-classpath`

### la classe GameMain.java :

- commande d'éxecution : `java -classpath classes othello.GameMain`

## l'archive éxécutable:

- création de l'archive éxécutable :

`.../tp5$  jar cvfe OthelloGame.jar othello.GameMain -C classes othello -C classes io  `

- execution de l'archive  :

`.../tp5$  java -jar OthelloGame.jar`