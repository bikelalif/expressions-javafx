# Expressions JavaFX

Calculateur d'expressions mathématiques avec interface graphique JavaFX.

## 📖 Description

Application de parsing et évaluation d'expressions mathématiques avec visualisation en arbre. Le projet utilise le pattern Composite pour représenter les expressions et propose une interface graphique intuitive.

### Fonctionnalités
- Parsing d'expressions mathématiques complexes
- Évaluation avec gestion des variables
- Affichage graphique en arbre de l'expression
- Simplification d'expressions
- Dérivation symbolique
- Interface graphique moderne avec JavaFX

## 🏗️ Structure du Projet

```
expressions-javafx/
├── src/
│   ├── application/        # Interface graphique JavaFX
│   │   ├── Main.java       # Point d'entrée
│   │   ├── MainFX.java     # Lancement JavaFX
│   │   ├── Controller.java # Contrôleur FXML
│   │   └── ExpressionsFrame.fxml
│   ├── expressions/        # Modèle d'expressions
│   │   ├── Expression.java # Interface principale
│   │   ├── AbstractExpression.java
│   │   ├── binary/         # Opérations binaires (+, -, *, /)
│   │   ├── terminal/       # Valeurs terminales (nombres, variables)
│   │   └── special/        # Expressions spéciales
│   ├── parser/             # Analyseur syntaxique
│   ├── logger/             # Système de logs
│   ├── tests/              # Tests unitaires
│   └── utils/              # Utilitaires
├── assets/                 # Ressources
├── docs/
│   └── TP-Expressions-JavaFX.pdf
└── README.md
```

## ��️ Technologies

- **Langage** : Java 17+
- **Interface** : JavaFX
- **Architecture** : MVC
- **Patterns** : Composite, Visitor

## 🚀 Installation & Exécution

### Prérequis
- JDK 17 ou supérieur
- JavaFX SDK

### Compilation et lancement
```bash
# Avec le JavaFX SDK configuré
javac --module-path $PATH_TO_JAVAFX --add-modules javafx.controls,javafx.fxml -d bin src/**/*.java
java --module-path $PATH_TO_JAVAFX --add-modules javafx.controls,javafx.fxml -cp bin application.MainFX
```

### Avec VS Code
Ouvrir le projet et lancer via la configuration `.vscode/launch.json`

## 📐 Concepts Implémentés

- **Pattern Composite** : Représentation hiérarchique des expressions
- **Pattern Visitor** : Parcours et opérations sur l'arbre
- **Parser récursif** : Analyse syntaxique descendante
- **Dérivation symbolique** : Calcul formel de dérivées
- **Simplification** : Réduction automatique des expressions

## 🎨 Interface

L'application propose :
- Zone de saisie d'expressions
- Visualisation graphique en arbre
- Panneau de variables
- Historique des calculs
- Boutons de simplification et dérivation

## 👨‍💻 Auteur

**Bilal KEFIF** - Étudiant ENSIIE

## 📄 Licence

Projet académique - ENSIIE
