# l2s4-projet-2025

# Equipe

- Solenn MARCOT
- Sofia BELKACEMI
- Melissa BELKACEMI
- Hugo LOUIS-JOSEPH

# Sujet

[Le sujet 2025](https://www.fil.univ-lille.fr/~varre/portail/l2s4-projet/sujet2025.pdf)

# Livrables

Les paragraphes concernant les livrables doivent être rempli avant la date de rendu du livrable. A chaque fois on décrira l'état du projet par rapport aux objectifs du livrable. Il est attendu un texte de plusieurs lignes qui explique la modélisation choisie, et/ou les algorithmes choisis et/ou les modifications apportées à la modélisation du livrable précédent.

Un lien vers une image de l'UML doit être fourni (une photo d'un diagramme UML fait à la main est suffisant).

## Livrable 1

### Atteinte des objectifs

La génération du plateau à été conçue avec succès et les problèmes trouvés ont été corrigés .

- Nous avons séparé les tuiles mer ainsi que les tuiles terre afin de pouvoir plus facilement réaliser des ajouts qui n'influeront pas sur l'autre .

- Pour représenter les tuiles ainsi que les ressources , nous avons opté pour une énumération qui regroupe à la fois le type de tuile ,ainsi que la ressource disponible sur cette tuile .
La ressource est ainsi un attribut de la tuile , on peut avoir par exemple une instance FOREST("WOOD") , qui représente une tuile de type FOREST dont l'attribut ressource vaut "WOOD" .
De cette manière , on peut facilement ajouter de nouveaux types de tuiles sans avoir à modifier tout le code , il suffit simplement de l'ajouter dans l'énumération .

- Afin d'identifier les îles , nous avons décidé de donner un identificateur à chaque tuile de type LAND , qui permet de regrouper les îles grâce à la méthode merge() . De cette manière , nous pourrons réaliser les comportements ultérieurs plus facilement , comme par exemple vérifier que le joueur possède un port sur une île sur laquelle il est installé , car , les îles sont stockées dans une table de hachage dont les clés sont les identificateurs des îles , et les valeurs sont les listes des tuiles appartenant à cette île .

- Pour la création du plateau, on a décidé de déterminer le nombre de tuiles Land de cette façon  _nbPlayer*6 + ALEA.nextInt((LENGTH*WIDTH)/3 - nbPlayer*6)_ pour s'assurer que le nombre maximum de Land est 1/3 du plateau et que son nombre minimum soit 6*nbPlayer pour s'assurer que les joueurs puissent atteindre les objectifs pour gagner dans les deux jeux

- La création du Board se fait de cette façon:

```
Board(nbPlayer, length, width)
on initialise les attributs
on crée un tableau de tuiles avec la longueur et la largeur
pour chaque case
    on crée une tuile mer
createBoard(nbPlayer)


createBoard(nbPlayer)
initialisation de nbLand
tant que nbLand > 0
    on choisit une case (x, y) aléatoire
    si c'est de la mer
        on la change en terre
        on diminue nbLand
        si elle n'a pas de voisins
            on change aléatoirement un de ses voisins en terre en lui donnant le même idIsland que celle ci
            on crée une liste avec les deux tuiles qu'on ajoute dans le hashmap island
            si ce voisin a un autre voisin
                on fusionne les deux iles et on modifie le hashmap
        sinon
            on fusionne les deux iles et on modifie le hashmap
```

### Diagramme UML

![diagramme UML livrable 1](UML/Livrable1.png)

### Instructions d'utilisation (à exécuter dans le terminal) :

Pour toutes les commandes suivantes, se positionner dans le dossier l-2-s-4-projet-2025-groupe-5

> Générer la documentation 

```
javadoc -sourcepath src -subpackages Board -d docs
```

> Compiler le code src et les tests 

```
javac -sourcepath src src/board/*.java -d classes && javac -classpath junit-console.jar:classes tests/board/*.java
```

> Executer

- Les tests:

```
java -jar junit-console.jar -classpath tests:classes -scan-classpath
```

- Le programme :

```
java -classpath classes board.Livrable1
```

> Créer un jar exécutable

```
jar cvfe livrable1.jar board.Livrable1 -C classes board
```

- Exécuter le jar

```
java -jar livrable1.jar
```

### Difficultés restant à résoudre

Pas de réelle difficulté visible pour le moment concernant le plateau ainsi que sa création .

## Livrable 2

### Atteinte des objectifs

Objectifs atteints , les bâtiments ont été implémentés par une classe chacun (Army,Farm,Harbor) , héritant de la classe Building .
L'amélioration d'un bâtiment se fait à l'intérieur de la classe concernée : Par exemple le bâtiment Army , lors de l'amélioration , le nom du bâtiment est modifié en Camp , et son attribut canUpgrade est mis à false .
Cela diminue le nombre de classes ainsi que la répétition de code .

La méthode Building.upgrade() est abstraite car certains bâtiments sont améliorables (Army,Farm) , et d'autres non (Harbor) , le code est donc différent .
On peut ainsi envisager deux nouvelles classes héritant de Building : UpgradableBuilding et NonUpgradableBuilding , qui sépare les bâtiments améliorables de ceux qui ne le sont pas .

Les ressources nécéssaires à la création d'un bâtiment ainsi que de son éventuelle amélioration sont stockées dans des HashMap ayant pour clé , des chaînes de caractères correspondant au matériau requis (provenant de LandType)
et ayant pour valeur , la quantité de ce matériau .

Par ailleurs , la classe Player qui permet de représenter un joueur possède également cette Map . De ce fait ,
lors de la création ainsi que de l'amélioration , on pourra réaliser une boucle sur chaque clé de la Map du bâtiment , et vérifier que le joueur à les ressources (avec Map.containsKey(ressource)) , et en quantité suffisante . (on retirera ensuite les dits matériaux si l'action est réalisée)

### Difficultés restant à résoudre

A nouveau , pas de difficulté visible pour le moment .

### Diagramme UML

![diagramme UML livrable 2](UML/Livrable2.png)

### Instructions d'utilisation (à exécuter dans le terminal) :

Pour toutes les commandes suivantes, se positionner dans le dossier l-2-s-4-projet-2025-groupe-5

> Générer la documentation 

```
javadoc -sourcepath src -subpackages Board Building Tile  -d docs
```

> Compiler le code src et les tests 

```
javac -sourcepath src src/game/*/*.java -d classes && javac -sourcepath src src/game/Livrable2.java -d classes && javac -classpath junit-console.jar:classes tests/*/*.java
```

> Executer

- Les tests:

```
java -jar junit-console.jar -classpath tests:classes -scan-classpath
```

- Le programme :

```
java -classpath classes game.Livrable2
```
en ajoutant la longueur et la largeur du plateau


> Créer un jar exécutable

```
jar cvfe Livrable2.jar game.Livrable2 -C classes game
```

- Exécuter le jar

```
java -jar Livrable2.jar
```
en ajoutant la longueur et la largeur du plateau

## Livrable 3

### Instructions d'utilisation (à exécuter dans le terminal) :

Pour toutes les commandes suivantes, se positionner dans le dossier l-2-s-4-projet-2025-groupe-5

> Générer la documentation 

```
javadoc -sourcepath src -subpackages game -d docs
```

> Compiler le code src et les tests 

```
javac -sourcepath src src/game/*/*.java -d classes && javac -sourcepath src src/game/Livrable3Demeter.java -d classes && javac -sourcepath src src/game/Livrable3Ares.java -d classes && javac -classpath junit-console.jar:classes tests/*/*.java
```

> Executer

- Les tests:

```
java -jar junit-console.jar -classpath tests:classes -scan-classpath
```

- Le programme :

```
java -classpath classes game.Livrable3Demeter <length> <width>
java -classpath classes game.Livrable3Ares <length> <width>
```
en ajoutant la longueur et la largeur du plateau

> Créer un jar exécutable

```
jar cvfe Livrable3Demeter.jar game.Livrable3Demeter -C classes game && jar cvfe Livrable3Ares.jar game.Livrable3Ares -C classes game
```

- Exécuter le jar

```
java -jar Livrable3Demeter.jar <length> <width> 
java -jar Livrable3Ares.jar <length> <width>
```
en ajoutant la longueur et la largeur du plateau

### Atteinte des objectifs

- Les objectifs semblent atteints , on peut effectuer manuellement ou automatiquement les actions .

- Pour représenter les actions , nous avons opté pour une classe abstraite Actions qui est héritée d'un bon nombre d'autres classes .
Les classes Build et Buy sont elles aussi abstraites , et regroupent toutes les actions modifiant le plateau ainsi que toutes les actions liées
à l'achat respectivement . Ces "sous classes" permettent de spécialiser les actions et les regrouper . Par exemple , toutes les actions ayant
en paramètre le plateau (hormis Attack) se situent dans Build , car il n'est pas nécéssaire d'avoir cette information lors d'un échange de ressource par exemple .

- Une action Destroy , héritant de Build à été mise en place , et permet , de détruire un bâtiment du joueur si il en possède au moins deux .
Une partie des matériaux (la moitié , arrondie à l'inférieur) lui est rendu . Nous avons choisi de rajouter cette Action pour le cas de figure suivant :

-> Le joueur est implanté sur des îles qui ne lui donnent pas les matériaux requis pour construire un port , et est donc coincé , et obligé de réaliser des échanges coûteux .
Grâce à cette action , il pourra alors construire plus d'autres bâtiments qui lui donneront des ressources à échanger , puis en détruire un afin d'y mettre un port à la place .

- Quand l'action Attack est effectuée, on demande au joueur qui attaque et au joueur attaqué si ils veulent utiliser leur arme secrète (si ils en ont une).
L'arme secrète permet d'avoir un lancer de dé supplémentaire , afin d'aider pour l'attaque ou la défense .

- L'action AddWarrior permet d'ajouter 1 seul guerrier à la fois à un bâtiment.

- L'action BuyThief possède un attribut nbThiefs qui représente le nombre de voleurs acceptés dans la partie. Ce nombre décrémente de 1 à chaque fois qu'un joueur achète un voleur. Un joueur ne peut acheter un voleur que si cet attribut est strictement positif.
L'action PLayThief quand à elle possède comme attribut l'action BuyThief. Ainsi, à chaque fois qu'un joueur utilise un voleur celui-ci "retourne" dans le jeu et le nbThiefs de buyThief incrémente de 1.

- À part pour les actions de type Build, toutes les actions qui ont un input ne donnent qu'une seule chance au joueur de donner une valeur valide. Si la valeur n'est pas valide, le joueur sera informé qu'il nest pas possible d'effectuer l'action et son tour sera passé.

- Certains attributs tels que random et global permettent respectivement de rendre l'éxécution d'une action nécéssitant un Input , aléatoire , ou permettre de l'éxécuter peu importe ou le joueur est implanté . Ce dernier attribut (global) , uniquement présent dans Build , est nécéssairement utilisé en début de partie , afin de placer les touts premiers bâtiments des joueurs , car la méthode getMap
présente dans Build , renverrait une liste vide , puisqu'elle regarde les tuiles disponibles des îles sur lesquelles le joueur est .
En d'autres termes , l'attribut global permet de "remplacer" temporairement un port .



### Difficultés restant à résoudre

Nous n'avons pas de difficulté visible pour le moment concernant les actions .

### Diagramme UML

![diagramme UML livrable 3](UML/Livrable3.png)

## Livrable 4

### Atteinte des objectifs

- Les objectifs ont été atteints. Les deux jeux fonctionnent correctement .

- Modélisation de la classe mère Game et des classes filles  AresGame et DemeterGame ainsi que des mains Ares et Demeter.

- La méthode gameStarter de la classe Game permet de faire les 2 premiers tours où les joueurs construisent 2 bâtiments gratuitement

- Le jeux vérifie après le tour de chaque joueur si celui-ci a gagné et s'arrête dès que c'est le cas 

- Dans le jeux Ares, si un joueur perd toutes ses tuile, il est éliminé

- Modification de l'action Attack qui ne fonctionnait pas comme souhaitée 

- Nous avons modifié l'affichage pour qu'il soit plus lisible. Les noms des tuiles ont des couleurs différente en fonction de leur type.Et lorsqu'elles
appartiennent à un joueur, elles ont le tileName de ce joueur . Nous avons aussi ajouté des descriptions aux actions pour rendre la lecture plus compréhenssible

- Traduction en anglais de toutes les phrases affichées dans les jeux

- Ajout du makefile

### Difficultés restant à résoudre

- Certains tests sont tous corrects quand ils sont éxécutés sur VsCode individuellement mais pas quand on les éxécute tous en même temps ou quand on éxécute la commande make test

- Si il n'y a que 2 joueurs et que l'objectif du joueur 2 est de conquérir une ile, celui-ci peut gagner dirrectement lors du deuxième tour la majorité du temps (pas de solution pour ce cas de figure)

### Instructions d'utilisation (à exécuter dans le terminal) :

Pour toutes les commandes suivantes, se positionner dans le dossier l-2-s-4-projet-2025-groupe-5

> Générer la documentation 

```
make doc
```

> Compiler le code src et les tests 

```
make cls
```

> Executer les tests:

```
make test
```

> Créer les jars exécutables:

```
make ares.jar
make demeter.jar
```

> Exécuter les jars:

```
java -jar jar/ares.jar <length> <width> <nb_players>
java -jar jar/demeter.jar <length> <width> <nb_players>
```
en ajoutant la longueur, la largeur du plateau et le nombre de joueurs

### Diagramme UML

![diagramme UML final partie 1](UML/UML1.png)
![diagramme UML final partie 2](UML/UML2.png)

# Journal de bord

Le journal de bord doit être rempli à la fin de chaque séance encadrée, et avant de quitter la salle. 

Pour chaque semaine on y trouvera :
- ce qui a été réalisé, les difficultés rencontrées et comment elles ont été surmontées (on attend du contenu, pas uniquement une phrase du type "tous les objectifs ont été atteints")
- la liste des objectifs à réaliser d'ici à la prochaine séance encadrée

## Semaine 1

### Ce qui a été réalisé

- Réfléxion sur la création aléatoire du plateau .

- Diagrammes UML des différentes classes et interfaces envisagées , 
* Interface Tuile , implémentée par la classes Mer et la classe abstraite Terre , qui permet de représenter les différents types de ressources pouvant être obtenues (et permet d'en ajouter d'autres au possible) , ainsi que leur affichage sur l'interface utilisateur

![diagramme UML séance 1](UML/UML_semaine1.png)

- Réflexion sur la gestion des joueurs et des bâtiments .

### Difficultés rencontrées

- Petits détails sur le plateau ainsi qu'au niveau de la compréhension du sujet , amenant à des prises de décision arbitraires qui dévient du sujet initial , mais apportent du nouveau .

### Objectifs pour la semaine

- Plus détailler l'UML et trouver comment implémenter les petits détails .

## Semaine 2

### Ce qui a été réalisé

- Changement dans l'UML : les ressources sont devenues une enumeration à la place d'une classe par type et ajout de la classe Board.

![diagramme UML séance 2](UML/UML_semaine2.png)

- on a implémenté l'enum des ressources et le début de Board

- Modification de la manière dont les îles sont gérées

### Difficultés rencontrées

- Manière de gérer la fusion les îles à la création du plateau. 

- Trouver toutes les méthodes nécessaires pour remplir le cahier des charges des 2 jeux.

### Objectifs pour la semaine

Programmer les classe de l'UML : 
- Solenn et Sofia sur les tuiles
- Hugo et Melissa sur le plateau

## Semaine 3

### Ce qui a été réalisé

- Correction des erreurs de la classe Board (toutes les îles ont le bon id).

- Actualisation de l'UML, avec les méthodes faites cette semaine.

- Ajout des classes de test sur les tuiles et le plateau.

### Difficultés rencontrées

- L'implémentation des tests du plateau.

- Problèmes avec git.

### Objectifs pour la semaine

- Finir les tests du plateau.

- Réfléchir à l'UML pour modéliser les bâtiments.

## Semaine 4

### Ce qui a été réalisé
- Débat sur l'utilité du port : produit-il des ressources.
- Début d'une modélisation des bâtiments à l'aide d'une classe abstraite Building et de classes héritantes .
- modification de l'affichage du board suite au mail du professeur , l'affichage prend désormais en compte la présence ou non d'un bâtiment , et l'affiche .
- finalisation du livrable 1
- réflexion à la modélisation des bâtiments

### Difficultés rencontrées

Choix entre une énumération et une classe abstraite avec de l'héritage pour modéliser les bâtiments.

### Objectifs pour la semaine

Faire l'UML des bâtiments selon notre choix.

## Semaine 5

### Ce qui a été réalisé

- L'UML des batiments avec une classe abstraite :
![diagramme UML séance 5](UML/UML_séance5.png)

- Ecriture du code des classes qui représentent les batiments

- Création des packages

### Difficultés rencontrées

- Gérer le nombre de ressources des batiments par rapport à la dimension qui est différente selon le jeu

- Se mettre d'accord sur les méthodes à utiliser

### Objectifs pour la semaine

Ajout des tests de Building

## Semaine 6

### Ce qui a été réalisé

- Nous avons ajouté des tests pour les bâtiments , géré les ressources nécéssaires pour leur construction et leur amélioration éventuelle , et implémenté une base de joueur avec une classe .    
Travail sur l'affichage pour le Livrable 2, nous avons décidé de laisser l'utilisateur choisir l'emplacement des bâtiments.
- Ajout d'une nouvelle méthode isNeighborOfSea(int ligne,int colonne) dans Board pour vérifier si une tuile Land est à côté d'une tuile Sea   
- Début d'une réflexion sur les actions , solution envisagée : une interface .

### Difficultés rencontrées

Faire en sorte que l'utilisateur puisse choisir où il veut placer les bâtiment dans le livrable 2.    
Pour les actions , une interface serait compliquée car la méthode partagée ne prendrait pas les mêmes paramètres.

### Objectifs pour la semaine

Finir le livrable 2.

## Semaine 7

### Ce qui a été réalisé

- Mise en place des actions -> Une classe abstraite Actions qui est héritée par toutes les actions possibles , qui partagent une méthode execute(Player player , Board board) qui permet d'éxécuter l'action avec le joueur donné sur le plateau donné . 

![diagramme UML séance 7](UML/UML_semaine7.png)

- Modification de LandType , un type de tuile peut désormais accueillir plusieurs ressources grâce à la modification de son attribut ressource qui devient une ArrayList<String> , en conséquent , quelques méthodes telles que harvest() de la classe Player sont modifiées .

- Modifications légères sur la classe Player concernant l'arme secrète (changement de type : boolean -> int) afin d'avoir la possibilité d'en obtenir plusieurs . (+ correction d'une typo)

### Difficultés rencontrées

### Objectifs pour la semaine

- Sofia s'occupe de réaliser les tests de la classe Player ainsi que d'ajouter et modifier quelques méthodes

- Hugo modifie les classes Army et Farm (ajouter les classes Exploitation et Camp pour retirer les String)

## Semaine 8

### Ce qui a été réalisé

- Correction d'erreurs d'inattention dans Farm

- Modification de la classe Player: les armes secrettes,les voleurs et les guerriers  seront maintenant stockés dans le hashmap ressources.

- Réflexion sur comment modéliser les actions qui ont besoin de paramètres

- Début mise en place des actions : AddWarriorsStock, BuySecretWeapon, BuyThief

- changement du type des ressources avec une enum Ressources qui contient également les armes secrètes et les guerriers

### Difficultés rencontrées

comment modéliser les actions qui ont besoin de paramètres

### Objectifs pour la semaine

Ecrire le code du reste des actions

## Semaine 9

### Ce qui a été réalisé

- Mise en place des méthodes liées au plateau , notamment celles de Build comme BuildFarm , BuildArmy , BuildHarbor ainsi UpgradeArmy et UpgradeFarm .
Pour vérifier si on peut les éxécuter ou non , on vérifie , si l'on veut construire , que l'on possède les matériaux suffisants et qu'il reste assez de place sur les îles sur lesquelles le joueur est implanté dans le cas ou il ne possèderait pas de port . Si l'on souhaite améliorer un bâtiment , on vérifie d'abord que le joueur possède le dit bâtiment , puis on regarde si il possède les matériaux nécéssaires .

- Petite modification dans Board car la méthode merge() créait des doublons ce qui entraînait des problèmes dans les classes Build (car on souhaite proposer les tuiles disponibles au joueur , et donc certaines tuiles seraient proposées deux fois) .

- Commencement de l'action Attack

### Difficultés rencontrées

- Difficultés liées à la mise de place de la classe Attack

### Objectifs pour la semaine

- Sofia va : Inverser l'attribution des attributs X et Y dans Board lors de la création des objets de type Tile , faire les actions liées à Buy

- Hugo va : Finir les actions liées à Build , en mettant des input par exemple . 

- Melissa va : Faire les actions liées au Voleur et aux Guerriers

- Solenn va : Faire les actions liées à Exchange et finir Attack

## Semaine 10

### Ce qui a été réalisé

- Plus de tests et docstrings

- Petits changements pour que les méthodes qui requièrent un input puissent s'éxécuter grâce à un random (choix aléatoire)

- Implémentation d'une action supplémentaire Destroy() qui permet de détruire un bâtiment du joueur concerné

### Difficultés rencontrées

- Faire un test sur une méthode contenant plusieurs input
-> solution trouvée

### Objectifs pour la semaine

- Finir les tests , par exemple de Destroy() , ainsi que sur la méthode à plusieurs input

- Faire le livrable 4

## Semaine 11

### Ce qui a été réalisé

- Plus de docstring , quelques modifications sur des classes de test (Attack) , continuation de l'action Attack , correction d'un problème sur l'action AddWarrior .

### Difficultés rencontrées

- La commande de compilation de la Docstring ne fonctionne pas

### Objectifs pour la semaine

- Mettre la classe Ressource dans un dossier , et modifier en conséquence les imports , et se pencher sur le système de points .

## Semaine 12

### Ce qui a été réalisé

- Création d'une classe abstraite Goal pour représenter les objectifs de Ares et des 3 sous classes pour les 3 objectifs possibles (conquérir un nombre de tuiles,  envahir une île, atteindre un certain nombre de guerriers dans ses rangs)

- Début des classes Main pour les 2 jeux Ares et Demeter

- Gestion des points des joueurs pour le jeu Demeter

- Modification de l'affichage pour le rendre plus lisible

### Difficultés rencontrées

- Choix sur la conception des objectifs:
* classe abstraite
* nombre de guerriers ou de tuiles a avoir

### Objectifs pour finaliser le projet

- Finir les Main (Solenn et Melissa sur Ares et Hugo et Sofia sur Demeter)

- Finir le diagramme UML

- Faire les tests

- Faire le diapo pour la soutenance