# L3-S5-Projet-2025/2026

# 1_ Présentation du binôme et du projet 
## Binôme

- Sofia BELKACEMI
- Melissa BELKACEMI

## Sujet du projet 
Ce projet consiste à concevoir et simuler un système de vélos en libre service. Le système gère des stations de location, différents types de vélos et d’accessoires, ainsi que les utilisateurs. Un centre de contrôle supervise la flotte, la redistribution des vélos et la maintenance. La simulation doit être réaliste et facilement extensible à d’autres moyens de transport urbains.

# 2_ HowTo
- liste des commandes :

##  Recuperer les sources du projet

```
~$ git clone <URL_DU_DEPOT>
```
en ajoutant l'url choisi pour cloner le dépot 

*pour les commandes suivantes , toujours se positionner dans le dossier coo_projet_l3*

## Générer la documentation 

```
javadoc -sourcepath src -subpackages station -d docs
```
- localisation de la documentation : docs/

## Compiler 
- le code src :

```
javac -sourcepath src src/station/*/*/*.java -d classes && javac -sourcepath src src/station/*/*.java -d classes && javac -sourcepath src src/station/*.java -d classes 
```
- les tests :

```
javac -classpath junit-console.jar:classes test/*.java
```
## Executer

- Les tests :

```
java -jar junit-console.jar -classpath tests:classes -scan-classpath
```

- Le programme :

```
java -classpath classes station.Rentmain

```


## Créer un jar exécutable

```
jar cvfe Rentals.jar station.Rentmain -C classes station
```

- Exécuter le jar

```
java -jar Rentals.jar

```


# 3_  Présentation d’éléments de code saillants 
##  Eléments de conception :

## Choix des Design Patterns utilisés :

### Décorateur – Accessoire :
Le design pattern decorateur est utilisé pour représenter la classes `Accessory` et ses classes filles. Cela  permet d’ajouter dynamiquement des fonctionnalités à un vélo (par ex. panier, sonnette, porte-bagages) sans modifier la classe `Vehicle`. Ainsi on peut combiner des accesoires et ajouter leur coût au coup total du vélo.

![véhicules et accessoires UML](UML/Vehicles_and_AccessoryUML.png  "")

### State – État du véhicule
le design pattern State est utilisé pour représenter la classe `State`et ses classes filles. Lorsqu'une action est faite sur un vélo  , son état change (disponible, loué, en maintenance, volé). Le comportement des méthodes (`rent()`, `returnV()`, `steal()`, `fix()`) dépend de l’état du vélo.

![états UML](UML/StateUML.png  "")

### Visitor – Mécaniciens
Les classes concernées sont `Visitor` et sa classe fille `Mechanic` . Ce design pattern permet d’ajouter des opérations sur les objets `Vehicle` (réparation, contrôle) sans modifier la classe `Vehicle`.Cela permet aussi d'envisager que d’autres corps de métier puissent interagir avec les vélos.

![visiteurs UML](UML/VisitorUML.png  "")


### Singleton – Centre de contrôle
On représente la classe `ControlCenter` par un singleton car  il doit y avoir une seule instance supervisant toutes les stations et tous les vélos.

### Strategy – Choix de distribution
les classes concernées sont l'interface `DistributionStrategy` et ses implémentations (`RoundRobinDistributionStrategy`, `RandomDistributionStrategy`). Ce design pattern permet de changer dynamiquement la stratégie de redistribution des vélos selon les besoins. Chaque stratégie est indépendante et interchangeable.

### Observer – Notifications du centre de contrôle
Les classes concernées sont `StationObserver` et `ControlCenter`. Le CentreControle doit être notifié automatiquement quand une action a été faite au niveau des stations de location.Cela permet au centre de réagir aux changements d’état sans coupler fortement les classes. Les stations sont représentées par la classe  `RentalStation ` qui implémente l'interface `Observable`. Nous avons décidé que les stations n'avaient qu'un seul observeur.

![centre de controle et strategies UML](UML/ControlCenter_and_StrategyUML.png  "")

![stations UML](UML/RentalStationUML.png  "")

## Autres classes

### User
Cette classe représente les utilisateurs
![visiutilisateursteurs UML](UML/UserUML.png  "")

### Thief
Cette classe représente les voleurs
![visiutilisateursteurs UML](UML/ThiefUML.png  "")

### Time
Cette classe est utiliser pour représente les intervalles de temps
![visiutilisateursteurs UML](UML/TimeUML.png  "")


## UML complet

![uml complet UML](UML/RentalUML.png  "")


# Avancement du projet :

## Semaine 1 
 - Lecture et compréhension du sujet .
 - création du dépot git .
 - commencement de la modélisation de l'UML sur papier  .
 - réflexion sur la creation des accessoires .

![premier UML](UML/UMLsemaine1.png  "")

## Semaine 2 
- création de la classe Accessory 
- modification de l'UML
- modification des classes de test VehicleTest et ses sous classes

![deuxiemme UML](UML/UMLsemaine2.jpg "")
## Semaine 3 
 - implémentation de la classe State pour représenter les differents etats possibles pour le véhicule (disponible, loué, en maintenance, volé)
 - ajout des methodes liées à State dans la classe Vehicle


## Semaine 4
- ajout de la classe ControlCenter
- modification de l'UML
- Comprehension du design pattern Observer

## Semaine 5
- Comprehension du sujet
- Changement de l'UML sur papier 

## Semaine 6
- modification des classes Accessory et State et changemet des tests 

## Semaine 7
- ajout de methodes dans la classe Vehicle 
- ajout des sous classes de la classe State
- ajout des classes de test des classes filles de State

## Semaine 8
- modification des classes de vehicule
- ajout de la classe RentalStation
- modificaton de ControlCenter

## Semain 9 
- implementation d'une classe user
- implementation d'une classe de test UserTest
- ajout de documentations sur toutes les classes du projet
- implementation de l'interface DistributionStrategy et des ses classes filles RoundRobinDistributionStrategy et RandomDistributionStrategy
- ajout des classes de tests pour les classes de distribution
- creation de la classe Time pour gerer les intervalles de temps 
- modification des tests de la classe Vehicles et ses sous classes 
- ajout de la classe Thief

## Semaine 10 
- ajout de methodes dans ControlCenter
- ajout des dernieres methodes de RentalStation
- implementation des classes de test restantes 
- création du main
- correction d'erreurs
