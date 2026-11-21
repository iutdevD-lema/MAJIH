# DOCUMENT DE CONCEPTION — PROJET DE JEU

Version : 0.1 
Date : 18/11/2026 
État : Réflexion initiale 
Statut : Conception en cours

## Règle client :
- Jeu educatif
	- Dimension ludique → jouer, s’amuser 
	- Dimension éducative → apprendre, s’exercer 
- Interface
	- mode texte : indispensable
	- (mais peut inclure de l’ascii art voire du pixel art)
- Temporalité
	-  « tour / tour » : indispensable
	- pas d’événementiel / temps réel

## Source Réflexion :
- [Paper Clip](https://www.youtube.com/watch?v=ZP7T6WAK3Ow)
- [Jeux de la Vie](https://www.youtube.com/watch?v=eMn43As24Bo)

## 1. Présentation générale
### 1.1. Concept
Fusion de deux jeux 
- Jeu de la vie
- Paper clip
Avec interpretation & collaboration de :
- [Ethann Gengembre](https://github.com/iutdevd-etge)
- [Leo Marquette](https://github.com/iutdevD-lema)

L'objectif n'est pas de reproduire ces deux jeux, mais de créer un jeu indépendant qui reprend certaines de leurs inspirations, selon notre vision avec les contraintes client.

### 1.2. Point de vue du joueur
Le joueur incarne une intelligence artificielle (IA), qui s'abbitue a etre majordomme et a pour objectif de répondre aux question de manière efficace et efficiant.

#### 1.2.1.  Interactions avec les humains
Les humains interagissent avec l'IA en lui adressant des requêtes.
Les interactions sont présentées par le script du jeu, qui joue le rôle des humains et communique avec le joueur.

#### 1.2.2. Système de questions et de réponses
Système de QCM est envisagé.
Principe général :
1. Un humain adresse une question ou une demande.
2. Le joueur doit répondre.
3. Sa réponse peut entraîner des avantages ou des désavantages dans le jeu.

##### 1.2.2.1 Exemples d'interactions envisagées

[Exemple](Note/Exemple.md)



### 1.3. Histoire
A DEFINIR (EN CONSERTATION)



## Contrainte

- éviter de rendre le jeu trop répétitif avec des QCM classiques (car pourrait devenir barbant)




### Commande (possible)
- /skill (commande pour apprendre)
	- -games
	- -book
	- -haking
- /work ou /working
	- s'entréner
- /search (demande de chercher une info peut connue et la donnée)
- /info
	- permet de voir le status du joueur
- 
- Human upgrade
	- user/ia/majod demande 


