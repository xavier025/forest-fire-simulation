# Forest Fire Simulation

## Contexte

Simulation de propagation d'un feu de forêt réalisée en Java 21 et Spring Boot.


## Règles de propagation

- Une ou plusieurs cases sont initialement en feu.
- À chaque étape :
  - une case en feu devient cendre ;
  - le feu se propage aux 4 voisins potentiels (s'ils ne sont pas déjà en feu ou brûlés) avec une probabilité p.
- Une case devenue cendre ne peut plus brûler.
- La simulation s'arrête lorsqu'il n'y a plus de case en feu.

## Architecture

- Controller : exposition de l'API REST
- SimulationService : chargement de la configuration et orchestration de la simulation
- FireSimulator : moteur principal de la simulation
- SpreadCalculator : calcul de la propagation du feu d'une étape à la suivante
- ForestGrid : représentation de l'état de la forêt à un instant donné


## Technologies

- Java 21
- Spring Boot
- Maven
- HTML / CSS / JavaScript


## Pré-requis :

- Java 21 (testé avec Eclipse Temurin 21)


## Lancement

### Avec Maven Wrapper (recommandé)

```bash
mvnw.cmd spring-boot:run
```
ou sous Linux/macOS :

```bash
./mvnw spring-boot:run
```
### Avec Maven installé localement

```bash
mvn spring-boot:run
```


## Interface

Accès :

```text
http://localhost:8080
```


## Configuration

Le fichier JSON `simulation-config.json` permet de définir :

- largeur de la grille (nombre entier)
- hauteur de la grille (nombre entier)
- probabilité de propagation (double entre 0.0 et 1.0)
- positions initiales du feu
- nombre maximal d'étapes


## Choix d'implémentation

L'API retourne l'ensemble des états successifs de la simulation (liste sous forme de JSON).

Ce choix permet :
- de conserver l'historique complet de la propagation ;
- de faciliter l'affichage simultané de toutes les étapes ;
- de dissocier complètement le moteur de simulation de l'interface graphique.

L'interface affiche simultanément toutes les étapes afin de faciliter l'analyse visuelle de la propagation du feu.


## Choix de l'algorithme du moteur de calcul

La propagation est calculée à l'aide d'un mécanisme de double buffer :

- une grille représente l'état courant ;
- une seconde grille est construite pour l'état suivant.

Cette approche garantit que toutes les propagations d'une étape sont calculées à partir d'un état cohérent et évite les effets de bord liés à des modifications en cours de calcul.


## Tests

Des tests unitaires ont été réalisés sur les principaux composants métier :

- initialisation de la grille à partir de la configuration ;
- validation des positions de départ ;
- arrêt correct de la simulation lorsque la probabilité de propagation est nulle.

## Aperçu de l'interface

![Texte alternatif](images/capture.png)
 