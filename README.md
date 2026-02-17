# Java Training

Ce dépôt contient maintenant une mini-plateforme Java d'apprentissage du Pulaar en mode console, pensée comme une base "hyper complexe" extensible (niveaux, recommandations, quiz, profil persistant).

## Application incluse: **Pulaar Mastery Lab**

### Fonctionnalités
- Parcours multi-niveaux: `BEGINNER`, `INTERMEDIATE`, `ADVANCED`
- Leçons structurées (objectif, vocabulaire, dialogue, note culturelle)
- Quiz interactifs notés avec score en pourcentage
- Moteur de recommandation de prochaine leçon selon la progression
- Profil utilisateur avec points, streak et sauvegarde locale

## Lancer l'application (Java pur)

### 1) Compiler
```bash
javac -d out $(find src/main/java -name "*.java")
```

### 2) Exécuter
```bash
java -cp out com.pulaar.academy.Main
```

## Structure
- `src/main/java/com/pulaar/academy/Main.java` : point d'entrée
- `model/` : entités pédagogiques
- `service/` : contenu, recommandation, session, persistance
- `ui/` : interface console

## Objectif
Fournir une base solide 100% Java, sans framework externe, pour évoluer vers:
- mode graphique (JavaFX/Swing),
- analytics détaillées,
- génération de contenu plus avancée,
- architecture modulaire complète.
