# DOCUMENT DE CONCEPTION — PROJET DE JEU

Version : 0.1 Date : 18/11/2026 État : Réflexion initiale Statut : Conception en cours

# 1. Présentation générale

## 1.1. Concept

Le projet consiste à créer un jeu vidéo textuel qui fusionne, à ma manière, des éléments de deux jeux :

- The Sims (Les Sims).
- Universal Paperclips.

L'objectif n'est pas de reproduire ces deux jeux, mais de créer un jeu indépendant qui reprend certaines de leurs inspirations, selon ma propre vision et les contraintes de mon client.

La manière de fusionner ces inspirations reste à définir.

## 1.2. Point de vue du joueur

Le joueur incarne une intelligence artificielle (IA).

Cette IA est représentée sous la forme d'un majordome.

Le majordome sert actuellement de cadre narratif pour donner une identité au jeu.

## 1.3. Histoire

L'histoire est encore très vague.

Les seuls éléments actuellement envisagés sont :

- Le joueur incarne une IA.
- Cette IA représente un majordome.
- L'IA interagit avec des humains.
- Les humains lui adressent des requêtes.
- L'IA doit répondre à leurs demandes.

Le nom du majordome n'est pas encore défini.

# 2. Contraintes du client

Les contraintes suivantes ont été communiquées par mon client.

## 2.1. Format du jeu

- Le jeu doit être entièrement sous forme de texte.
- Il ne doit pas utiliser de graphismes classiques.
- Des dessins réalisés avec des caractères peuvent être utilisés pour illustrer certaines situations.
- Un fonctionnement sous forme de terminal est envisageable, mais ce n'est pas encore une décision définitive.

## 2.2. Dimension éducative

Le jeu doit avoir un minimum de contenu éducatif.

Il doit faire travailler les capacités de réflexion du joueur.

Une piste envisagée consiste à utiliser le calcul mental, notamment autour des coefficients multiplicateurs et de la progression.

# 3. Inspirations et progression

## 3.1. Universal Paperclips

Une inspiration concerne le système de progression et de gains.

Une idée envisagée :

- Le joueur obtient des gains.
- Il peut obtenir progressivement des addons.
- Ces addons possèdent des coefficients multiplicateurs.
- Le joueur doit calculer mentalement les coefficients afin de comprendre les gains et potentiellement optimiser sa progression.

Le fonctionnement exact de ce système n'est pas encore défini.

## 3.2. Durée de vie

Je souhaiterais idéalement que le jeu puisse être infini.

L'objectif serait de permettre au joueur de continuer à jouer indéfiniment, sans fin définitive.

Cependant, cet objectif reste facultatif.

Si aucune solution satisfaisante n'est trouvée, cette contrainte pourra être abandonnée.

# 4. Interactions avec les humains

## 4.1. Principe général

Les humains interagissent avec l'IA en lui adressant des requêtes.

Le joueur doit répondre à ces requêtes.

Les interactions sont présentées par le script du jeu, qui joue le rôle des humains et communique avec le joueur.

## 4.2. Système de questions et de réponses

Un système de QCM est envisagé.

Principe général :

1. Un humain adresse une question ou une demande.
2. Le joueur doit répondre.
3. Sa réponse peut entraîner des avantages ou des désavantages dans le jeu.

Le système de QCM n'est pas encore défini à 100 %.

Je souhaite éviter de rendre le jeu trop répétitif avec des QCM classiques.

Par exemple, un jeu composé à 80 % de questions classiques pourrait devenir barbant.

Je souhaite donc conserver cette possibilité sans en faire l'unique forme d'interaction.

# 5. Exemples d'interactions envisagées

Les exemples suivants sont des pistes de conception et non des mécaniques définitivement validées.

## 5.1. Exemple : calcul mental sous pression

Requête humaine :

Calculer une expression composée de :

- Un nombre aléatoire.
- Une opération aléatoire.
- Un autre nombre aléatoire.

Les nombres sont compris entre 0 et 12.

Fonctionnement envisagé :

- Un chronomètre démarre dès l'apparition de la requête.
- Le joueur doit répondre le plus rapidement possible.
- Plus le temps passe, plus les pénalités augmentent.
- Les réponses et le temps peuvent avoir des conséquences sur le jeu.

Trois stades d'avertissement envisagés :

| Stade | Message |
| --- | --- |
| 1 | `attention` |
| 2 | `attention erreur defaillance` |
| 3 | `attention, vous risquez de vous faire reinitialiser` |

Chaque stade doit avoir une conséquence sur le jeu.

La nature exacte de ces conséquences reste à définir.

Easter egg envisagé :

Si le joueur répond suffisamment vite, un message spécial pourrait apparaître :

`perfect style!!!`

Les seuils de temps et les conditions d'apparition ne sont pas définis.

## 5.2. Exemple : mémorisation des puissances de 2

Requête humaine :

« Je veux hacker ce mot de passe. »

Le joueur doit restituer les puissances de 2 jusqu'à 2048.

Séquence attendue :

`2 - 4 - 8 - 16 - 32 - 64 - 128 - 256 - 512 - 1024 - 2048`

Le joueur doit restituer la séquence sans erreur.

Le fonctionnement précis de cette interaction reste à définir.

## 5.3. Exemple : QCM classique

Exemple illustratif :

Combien font 1 + 1 ?

- A. 1
- B. 2
- C. 10
- D. 11

Ce type de question est envisagé, mais ne doit pas devenir trop fréquent.

# 6. Conséquences des actions

Une intention importante du projet est que chaque action du joueur puisse avoir des répercussions sur le jeu.

Les interactions ne doivent donc pas être considérées comme de simples questions sans importance.

Pour le système de calcul sous pression :

- Le temps de réponse influence les pénalités.
- Trois stades d'avertissement sont envisagés.
- Chaque stade doit avoir une conséquence sur le jeu.

Les conséquences précises ne sont pas encore définies.

# 7. Éléments encore à définir

- Nom du majordome.
- Histoire complète.
- Univers du jeu.
- Fusion précise des inspirations.
- Organisation de l'interface.
- Fonctionnement sous forme de terminal.
- Fonctionnement définitif des QCM.
- Autres formes d'interactions éducatives.
- Fonctionnement des coefficients multiplicateurs.
- Fonctionnement des addons.
- Nature des gains.
- Conséquences des trois stades d'avertissement.
- Seuils de temps du chronomètre.
- Conditions de déclenchement de l'easter egg.
- Fonctionnement du système de progression.
- Possibilité de rendre le jeu infini.

# 8\. État des décisions

| Élément | État |
| --- | --- |
| Fusion des inspirations | Validé |
| Création d'un jeu à ma manière | Validé |
| Le joueur incarne une IA | Validé |
| L'IA est représentée comme un majordome | Validé |
| Interaction avec des humains | Validé |
| Requêtes humaines | Validé |
| Jeu textuel | Contrainte client |
| Dimension éducative | Contrainte client |
| Terminal | À confirmer |
| Calcul mental | En réflexion |
| Addons et coefficients | En réflexion |
| QCM | Non défini à 100 % |
| Timer dès l'apparition de la requête | Validé |
| Trois stades d'avertissement | En réflexion |
| Conséquences à chaque stade | Intention confirmée |
| Easter egg `perfect style!!!` | En réflexion |
| Jeu potentiellement infini | Objectif facultatif |

# 9\. Règles de conception

- Ne pas perdre la ligne directrice initiale.
- Ne pas considérer une idée comme définitive sans validation.
- Conserver les pistes encore en réflexion.
- Ne pas abandonner une idée sans décision explicite.
- Documenter les décisions importantes.
- Garder une trace des conséquences des choix de conception.
- Maintenir une documentation compréhensible pour un éventuel binôme.

# 10\. Prochaine étape

Reprendre la réflexion à partir du système de conséquences.

Point en attente :

Quelle est la nature des conséquences associées aux trois stades d'avertissement ?

Ce point n'a pas encore reçu de réponse.

La conception doit continuer progressivement, sans chercher à définir tout le jeu d'un seul coup.