# RoboCup Home Simulation with GAIA

A multi-agent system simulation for RoboCup Home competition, implemented using the GAIA methodology, JADE framework, and JavaFX for the user interface.

## Overview

This project simulates a home environment where multiple intelligent agents collaborate to perform tasks. The system uses the GAIA (General Architecture for Intelligent Agents) methodology to design and organize the agents, their roles, and interactions.

## Features

- **Multi-Agent Architecture**: Implements various agents including Controller, Robot, Environment, and UI agents
- **GAIA Methodology**: Follows GAIA principles for agent organization and interaction protocols
- **Real-time Simulation**: JavaFX-based graphical interface for monitoring and interacting with the simulation
- **Task Coordination**: Centralized control with distributed execution
- **Modular Design**: Clean separation of concerns with roles and protocols

## Architecture

### Agents
- **ControllerAgent**: Central coordinator that manages task assignment and system oversight
- **RobotAgent**: Executes physical tasks in the home environment
- **EnvironmentAgent**: Monitors and reports on the state of the home environment
- **UIAgent**: Handles user interface interactions and displays

### Roles
- **ControllerRole**: Defines the responsibilities of the controller agent
- **RobotRole**: Specifies robot agent capabilities and behaviors
- **EnvironmentRole**: Manages environment monitoring tasks

### Interaction Protocols
- **TaskAssignment**: Protocol for assigning tasks from controller to robots
- **EnvironmentUpdate**: Protocol for updating environment state
- **StatusReport**: Protocol for agents to report their status to the controller

## Technologies Used

- **JADE (Java Agent DEvelopment Framework)**: For implementing the multi-agent system
- **JavaFX**: For the graphical user interface
- **Maven**: For project build and dependency management
- **GAIA Methodology**: For agent system design and organization

## Prerequisites

- Java 8 or higher
- Maven 3.x

## Installation

1. Clone the repository:
   ```bash
   git clone https://github.com/helqadiri03/RoboCupHome.git
   cd RoboCupHome
   ```

2. Build the project:
   ```bash
   mvn clean compile
   ```

## Usage

Run the application:
```bash
mvn exec:java -Dexec.mainClass="robocuphome.gaia.MainContainerGAIA"
```

Or package and run:
```bash
mvn package
java -jar target/robocuphome-simulation-1.0-SNAPSHOT.jar
```

The JavaFX application will start, displaying the home environment simulation with agent interactions.

## Project Structure

```
src/main/java/robocuphome/gaia/
├── MainContainerGAIA.java          # Main application entry point
├── agents/
│   ├── ControllerAgent.java
│   ├── EnvironmentAgent.java
│   └── RobotAgent.java
├── architecture/
│   └── OrganizationalStructure.java
├── interactions/
│   └── InteractionProtocols.java
├── roles/
│   ├── ControllerRole.java
│   ├── EnvironmentRole.java
│   └── RobotRole.java
└── ui/
    ├── AgentInteractionPanel.java
    ├── HomeEnvironmentPanel.java
    └── UIAgent.java
```

## Configuration

- JADE platform configuration is defined in `APDescription.txt`
- MTP (Message Transport Protocol) settings in `MTPs-RoboCupHome-GAIA-Main.txt`

## Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## License

This project is licensed under the MIT License - see the LICENSE file for details.

## Acknowledgments

- RoboCup Federation for the Home competition framework
- JADE community for the agent development framework
- GAIA methodology developers for the agent design approach

1. Pourquoi JADE ?
Qu'est-ce que JADE ?
JADE est un framework open-source conçu pour le développement de systèmes multi-agents (SMA). Il repose sur la plateforme FIPA (Foundation for Intelligent Physical Agents), qui définit des standards pour les interactions entre agents intelligents. JADE fournit une infrastructure robuste pour créer, gérer et faire interagir des agents autonomes dans un environnement distribué.

Pourquoi choisir JADE dans ce projet ?

a. Support des agents intelligents
Ce projet repose sur un système multi-agents où chaque agent (ControllerAgent, RobotAgent, EnvironmentAgent, etc.) a des responsabilités spécifiques.
JADE simplifie la création et la gestion de ces agents en fournissant des classes et des outils prêts à l'emploi pour :
      Créer des agents autonomes.
      Gérer leur cycle de vie (création, exécution, destruction).
      Faciliter leur communication via des messages standardisés.

b. Communication FIPA-compliante

Les agents doivent interagir entre eux via des protocoles d'interaction comme TaskAssignment , EnvironmentUpdate , et StatusReport .
JADE implémente les standards FIPA pour les communications entre agents, garantissant une interaction fluide et fiable. Par exemple :
            Utilisation du protocole ACL (Agent Communication Language) pour échanger des messages structurés.
            Gestion des comportements réactifs ou proactifs des agents.

c. Plateforme distribuée
JADE permet de déployer des agents sur plusieurs machines dans un environnement distribué. Cela est particulièrement utile si :
            Le RobotAgent doit être exécuté sur un robot physique distant.
            L'interface utilisateur (UIAgent ) doit être accessible depuis une machine différente.
La plateforme JADE inclut un Main Container (conteneur principal) et des Remote Containers (conteneurs distants) pour gérer la distribution des agents.

d. Simplicité de développement
JADE fournit des API simples et bien documentées pour développer des agents et leurs comportements. Les développeurs peuvent se concentrer sur la logique métier sans avoir à réinventer la roue pour la gestion des agents ou des communications.

e. Extensibilité
JADE est hautement extensible. Il est possible d'intégrer des fonctionnalités supplémentaires, telles que :
            Des interfaces graphiques pour surveiller les agents.
            Des outils de débogage et de supervision.
            Des plugins pour des besoins spécifiques.

Rôle de JADE dans ce projet
Dans ce projet, JADE joue les rôles suivants :

a. Gestion des agents
      JADE crée et supervise tous les agents (ControllerAgent, RobotAgent, EnvironmentAgent, etc.).
      Il gère leur cycle de vie et leurs interactions.
b. Communication entre agents
      JADE facilite les échanges de messages entre agents via des protocoles standardisés (par exemple, ACL pour TaskAssignment et StatusReport ).
c. Orchestration centralisée
      Le ControllerAgent peut être configuré comme un agent central dans JADE, coordonnant les actions des autres agents.
d. Déploiement distribué
      Si nécessaire, JADE permet de déployer des agents sur différentes machines tout en maintenant une communication transparente.
      
Avantages de JADE pour ce projet
      Standardisation : JADE respecte les normes FIPA, garantissant une compatibilité et une interopérabilité élevées.
      Facilité de déploiement : JADE simplifie le déploiement d'agents dans un environnement distribué.
      Robustesse : JADE est une solution mature et éprouvée pour les systèmes multi-agents.
      Extensibilité : JADE permet d'ajouter facilement de nouveaux agents ou fonctionnalités.

2. Pourquoi JavaFX ?
Qu'est-ce que JavaFX ?
JavaFX est un framework moderne pour le développement d'applications graphiques en Java. Il offre une API riche pour créer des interfaces utilisateur interactives et dynamiques. Contrairement à Swing (un ancien framework GUI), JavaFX est plus performant, flexible et visuellement attrayant.

Pourquoi choisir JavaFX dans ce projet ?

a. Interface utilisateur interactive
Le projet nécessite une interface utilisateur (UIAgent ) pour :
            Afficher l'état du système (par exemple, l'état du robot ou de l'environnement).
            Permettre aux utilisateurs d'interagir avec le système (par exemple, assigner des tâches au robot).
JavaFX permet de créer des interfaces graphiques modernes et intuitives, adaptées à ces besoins.

b. Intégration avec Java
Étant donné que JADE est basé sur Java, JavaFX s'intègre naturellement avec le reste du projet. Cela simplifie le développement car :
            Les données des agents peuvent être directement affichées dans l'interface.
            Les événements de l'interface peuvent être transmis aux agents pour déclencher des actions.
            
c. Performances et animations
JavaFX prend en charge les animations, les transitions et les graphiques 2D/3D, ce qui est utile pour :
            Visualiser l'état de l'environnement ou les mouvements du robot.
            Créer des tableaux de bord interactifs pour surveiller le système.
            
d. Flexibilité et personnalisation
            JavaFX propose un langage de description d'interface appelé FXML , qui permet de séparer la conception graphique du code métier.
            Les styles CSS peuvent être utilisés pour personnaliser l'apparence de l'interface.
            
e. Disponibilité de bibliothèques tierces
JavaFX bénéficie d'une large communauté et de nombreuses bibliothèques tierces pour ajouter des fonctionnalités avancées, telles que des graphiques complexes ou des cartes interactives.

Rôle de JavaFX dans ce projet
Dans ce projet, JavaFX joue les rôles suivants :

a. Visualisation de l'état du système
      JavaFX est utilisé pour afficher l'état du RobotAgent et de l'EnvironmentAgent en temps réel.
      Par exemple, il peut montrer :
            La position du robot dans l'environnement.
            Les tâches en cours ou terminées.
      
b. Interaction utilisateur
JavaFX permet aux utilisateurs d'interagir avec le système via l'interface graphique. Par exemple :
      Assigner des tâches au robot.
      Modifier l'état de l'environnement.

Avantages de JavaFX pour ce projet
            Modernité : JavaFX est un framework moderne qui offre des performances supérieures à Swing.
            Intégration avec Java : Comme JADE, JavaFX est basé sur Java, ce qui simplifie l'intégration.
            Flexibilité : JavaFX permet de créer des interfaces personnalisées et dynamiques.
            Visuel attrayant : JavaFX prend en charge des graphismes avancés et des animations fluides.
            Communauté active : Une large communauté et de nombreuses ressources sont disponibles pour aider au développement.
            
Conclusion
Le choix de JADE et JavaFX dans ce projet est motivé par leurs capacités respectives à répondre aux besoins spécifiques du système multi-agents et de l'interface utilisateur :
      JADE est choisi pour sa capacité à gérer efficacement les agents, leurs interactions et leur déploiement distribué.
      JavaFX est choisi pour sa flexibilité et ses performances dans le développement d'interfaces utilisateur modernes et interactives.
En combinant ces deux technologies, le projet bénéficie d'une architecture robuste, modulaire et visuellement attrayante, parfaitement adaptée à ses objectifs.

--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

Identification des rôles : Analyse détaillée

Dans le cadre de ce projet, trois rôles principaux ont été identifiés : ControllerRole , RobotRole , et EnvironmentRole . Chaque rôle est défini par ses responsabilités , ses permissions , et ses activités . Ces éléments sont essentiels pour garantir que chaque agent remplisse sa mission tout en respectant les contraintes du système.

1. ControllerRole
Responsabilités (Liveness Properties)
Les responsabilités d'un rôle définissent les actions ou objectifs qu'il doit accomplir pour contribuer au bon fonctionnement du système. Pour le ControllerRole , ces responsabilités incluent :

Coordination centrale : Le ControllerAgent doit coordonner les actions des autres agents (RobotAgent, EnvironmentAgent, UIAgent).
      Assignation des tâches : Il doit assigner des tâches spécifiques au RobotAgent via le protocole TaskAssignment .
      Mise à jour de l'environnement : Il doit envoyer des mises à jour à l'EnvironmentAgent via le protocole EnvironmentUpdate .
      Réception des rapports d'état : Il doit collecter les rapports d'état des agents subordonnés (RobotAgent, EnvironmentAgent) via le protocole StatusReport .
      Prise de décision : Sur la base des informations reçues, il doit prendre des décisions pour ajuster les actions du système.
      Permissions (Safety Properties)
      
Les permissions définissent les limites et les contraintes que le rôle doit respecter pour assurer la sécurité et la cohérence du système. Pour le ControllerRole , ces permissions incluent :
      Accès exclusif aux décisions stratégiques : Seul le ControllerAgent peut initier des actions globales (par exemple, assigner des tâches ou mettre à jour l'environnement).
      Validation des états : Le ControllerAgent doit vérifier que les états rapportés par les autres agents sont valides avant de prendre des décisions.
      Gestion des conflits : En cas de conflit entre les agents (par exemple, une tâche impossible à exécuter), le ControllerAgent a l'autorité exclusive pour résoudre ces situations.
      
Activités  
Les activités décrivent les actions concrètes que le rôle effectue dans le système. Pour le ControllerRole , ces activités incluent :
      Surveillance continue : Le ControllerAgent surveille en permanence l'état des autres agents et de l'environnement.
      Communication proactive : Il envoie régulièrement des messages aux agents subordonnés (tâches, mises à jour, demandes de statut).
      Traitement des données : Il analyse les rapports d'état reçus pour prendre des décisions éclairées.
      Adaptation dynamique : En fonction des changements dans l'environnement ou des performances des agents, il ajuste les plans d'action.
      
2. RobotRole
Responsabilités (Liveness Properties)
Le RobotRole est responsable de l'exécution physique des tâches assignées par le ControllerAgent. Ses responsabilités incluent :
      Exécution des tâches physiques : Le RobotAgent doit effectuer les actions spécifiées par le ControllerAgent (par exemple, se déplacer, manipuler des objets).
      Rapport d'état : Il doit régulièrement envoyer des rapports d'état au ControllerAgent via le protocole StatusReport .
      Respect des délais : Il doit terminer les tâches dans les délais impartis.
      Gestion des erreurs : En cas d'impossibilité d'exécuter une tâche, il doit signaler cette situation au ControllerAgent.
   
Permissions (Safety Properties)
Les permissions du RobotRole définissent les limites de son autonomie et de ses actions. Elles incluent :
      Exécution restreinte aux tâches assignées : Le RobotAgent ne peut exécuter que les tâches qui lui ont été explicitement assignées par le ControllerAgent.
      Respect des contraintes physiques : Il ne doit pas dépasser ses capacités physiques (par exemple, portée maximale, vitesse maximale).
      Non-initiation d'actions indépendantes : Le RobotAgent ne peut pas prendre d'initiatives sans autorisation explicite du ControllerAgent.
      
Activités
Les activités du RobotRole incluent :
      Réception des instructions : Le RobotAgent reçoit des tâches via le protocole TaskAssignment .
      Exécution des actions : Il exécute les actions physiques nécessaires pour accomplir la tâche.
      Envoi de rapports : Il envoie régulièrement des rapports d'état au ControllerAgent pour informer de son progrès ou de ses difficultés.
      Gestion des anomalies : En cas d'échec ou de problème, il notifie immédiatement le ControllerAgent.
      
3. EnvironmentRole
Responsabilités (Liveness Properties)
Le EnvironmentRole est responsable de la gestion et de la surveillance de l'état de l'environnement. Ses responsabilités incluent :
      Suivi de l'état de l'environnement : L'EnvironmentAgent doit surveiller en permanence l'état de l'environnement (par exemple, obstacles, température, lumière).
      Mise à jour de l'état : Il doit réagir aux mises à jour envoyées par le ControllerAgent via le protocole EnvironmentUpdate .
      Notification des changements : Il doit informer le ControllerAgent de tout changement significatif dans l'environnement.
      Simulation de l'environnement : Dans certains cas, il peut simuler des scénarios environnementaux pour tester le comportement du système.
   
Permissions (Safety Properties)
Les permissions du EnvironmentRole définissent les limites de son action sur l'environnement. Elles incluent :
      Modification uniquement autorisée par le ControllerAgent : L'EnvironmentAgent ne peut modifier l'état de l'environnement que sur instruction du ControllerAgent.
      Respect des contraintes physiques : Les modifications apportées à l'environnement doivent être réalistes et conformes aux lois physiques.
      Non-initiation d'actions indépendantes : L'EnvironmentAgent ne peut pas modifier l'environnement de manière autonome sans autorisation.
      
Activités
Les activités du EnvironmentRole incluent :
      Surveillance continue : L'EnvironmentAgent surveille en permanence l'état de l'environnement.
      Réception des mises à jour : Il reçoit des instructions du ControllerAgent via le protocole EnvironmentUpdate .
      Application des modifications : Il applique les modifications nécessaires à l'environnement.
      Envoi de notifications : Il envoie des notifications au ControllerAgent en cas de changements significatifs.
      
Conclusion
Chaque rôle (ControllerRole , RobotRole , EnvironmentRole ) joue un rôle clé dans le bon fonctionnement du système multi-agents. Leur définition en termes de responsabilités , permissions et activités garantit que chaque agent remplit sa mission tout en respectant les contraintes du système. Cette approche structurée permet de maintenir une organisation claire et une collaboration efficace entre les agents.

-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

Modèle d'interactions : Protocoles d'interaction entre les rôles

Les protocoles d'interaction définissent les règles et les formats de communication entre les agents pour assurer une collaboration efficace. Dans ce projet, trois protocoles principaux ont été identifiés : TaskAssignment , EnvironmentUpdate , et StatusReport . Chaque protocole est détaillé ci-dessous en termes de ses participants , objectifs , format des messages , et séquence d'interaction .

1. TaskAssignment
Participants
      Initiateur : ControllerRole (implémenté par le ControllerAgent)
      Répondant : RobotRole (implémenté par le RobotAgent)
   
Objectif
Ce protocole permet au ControllerAgent d'assigner une tâche spécifique au RobotAgent . Il garantit que le RobotAgent reçoit des instructions claires et peut fournir une réponse concernant l'acceptation de la tâche.

Format des messages
Le message TaskAssignment contient les champs suivants :
Inputs (du ControllerAgent vers le RobotAgent) :
      taskType : Type de tâche à exécuter (par exemple, "Move", "PickUp", "Drop").
      taskLocation : Emplacement ou coordonnées associées à la tâche.
      taskPriority : Priorité de la tâche (par exemple, "High", "Medium", "Low").
Outputs (du RobotAgent vers le ControllerAgent) :
acceptance : Indique si le RobotAgent accepte la tâche (par exemple, "Accepted", "Rejected").
estimatedCompletionTime : Temps estimé pour terminer la tâche.

Séquence d'interaction
Le ControllerAgent envoie un message TaskAssignment au RobotAgent avec les détails de la tâche.
Le RobotAgent analyse la tâche et répond avec son acceptation ou son refus, ainsi qu'une estimation du temps nécessaire pour terminer la tâche.
Si la tâche est acceptée, le RobotAgent commence à l'exécuter.

2. EnvironmentUpdate
Participants
      Initiateur : ControllerRole (implémenté par le ControllerAgent)
      Répondant : EnvironmentRole (implémenté par l'EnvironmentAgent)
   
Objectif
Ce protocole permet au ControllerAgent de mettre à jour l'état de l'environnement via l'EnvironmentAgent . Cela peut inclure des modifications telles que l'ajout d'obstacles, la modification de la température, ou toute autre action affectant l'environnement.

Format des messages
Le message EnvironmentUpdate contient les champs suivants :
      Inputs (du ControllerAgent vers l'EnvironmentAgent) :
      updateType : Type de mise à jour (par exemple, "AddObstacle", "ChangeTemperature").
      updateParameters : Paramètres spécifiques liés à la mise à jour (par exemple, position de l'obstacle, nouvelle température).

Outputs (de l'EnvironmentAgent vers le ControllerAgent) :
updateSuccess : Indique si la mise à jour a été appliquée avec succès (par exemple, "Success", "Failure").
currentState : État actuel de l'environnement après la mise à jour.

Séquence d'interaction
Le ControllerAgent envoie un message EnvironmentUpdate à l'EnvironmentAgent avec les détails de la mise à jour.
L'EnvironmentAgent applique la mise à jour et renvoie une confirmation au ControllerAgent .
Le ControllerAgent utilise cette confirmation pour ajuster ses décisions futures.

3. StatusReport
Participants
      Initiateur : RobotRole (implémenté par le RobotAgent)
      Répondant : ControllerRole (implémenté par le ControllerAgent)
   
Objectif
Ce protocole permet au RobotAgent de signaler régulièrement son état au ControllerAgent . Cela inclut des informations telles que sa position actuelle, la tâche en cours, et le niveau de batterie.

Format des messages
Le message StatusReport contient les champs suivants :
Inputs (du RobotAgent vers le ControllerAgent) :
      currentLocation : Position actuelle du robot.
      currentTask : Tâche actuellement en cours (ou "Idle" si aucune tâche n'est en cours).
      batteryLevel : Niveau de batterie restant (en pourcentage).

Outputs (du ControllerAgent vers le RobotAgent) :
acknowledgement : Confirmation de réception du rapport (par exemple, "Acknowledged").
newInstructions : Nouvelles instructions ou ajustements à apporter (facultatif).

Séquence d'interaction
Le RobotAgent envoie périodiquement un message StatusReport au ControllerAgent avec son état actuel.
Le ControllerAgent reçoit le rapport et peut envoyer de nouvelles instructions si nécessaire.
Le RobotAgent ajuste son comportement en fonction des nouvelles instructions.

Conclusion
Ces trois protocoles d'interaction (TaskAssignment , EnvironmentUpdate , et StatusReport ) définissent clairement les règles de communication entre les agents dans le système multi-agents. Ils garantissent que chaque agent remplit son rôle tout en respectant les contraintes du système. La structure formelle de ces protocoles facilite également leur implémentation dans un framework comme JADE.

-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

![image](https://github.com/user-attachments/assets/aa722309-c59c-4975-8a01-bfbdd25af3e1)


Analyse de l'architecture fournie
L'architecture que vous avez fournie est une représentation visuelle des connexions entre les différents agents et composants du système. Voici une analyse détaillée de cette architecture, en lien avec la conception architecturale selon GAIA.

1. Structure organisationnelle : Hiérarchie centralisée
Observations sur le diagramme
      Le ControllerAgent est placé au sommet de la hiérarchie.
      Les autres agents (RobotAgent , UIAgent , EnvironmentAgent ) sont connectés directement ou indirectement au ControllerAgent.
      Les InteractionPanel et EnvironmentPanel servent d'interfaces pour interagir avec l'environnement physique ou simulé.
   
Hiérarchie centralisée
Le ControllerAgent joue un rôle central en coordonnant toutes les actions :
      Il communique avec le RobotAgent pour assigner des tâches.
      Il communique avec le UIAgent pour recevoir des commandes utilisateur.
      Il communique avec le EnvironmentAgent pour mettre à jour l'état de l'environnement.
Cette structure reflète une hiérarchie centralisée , où le ControllerAgent agit comme un coordinateur central.

2. Règles organisationnelles : Interactions entre agents
Règles principales
Centralisation des décisions :
      Toutes les décisions stratégiques émanent du ControllerAgent .
      Les agents subordonnés (RobotAgent, EnvironmentAgent, UIAgent) agissent sous sa supervision.
   
Protocoles standardisés :
Les interactions suivent des protocoles bien définis :
      TaskAssignment : Pour assigner des tâches au RobotAgent.
      EnvironmentUpdate : Pour mettre à jour l'état de l'environnement via l'EnvironmentAgent.
      StatusReport : Pour collecter des rapports d'état des agents subordonnés.
      
Validation des actions :
      Avant d'exécuter une action, les agents subordonnés doivent valider les instructions reçues du ControllerAgent.
      En cas d'impossibilité d'exécuter une tâche, ils signalent immédiatement la situation au ControllerAgent.
      
Séparation des responsabilités :
Chaque agent a un rôle unique :
      RobotAgent : Exécution des tâches physiques.
      EnvironmentAgent : Gestion de l'état de l'environnement.
      UIAgent : Interface utilisateur pour surveiller et contrôler le système.
      
Communication synchrone et asynchrone :
      Certaines interactions (comme TaskAssignment ) sont synchrones.
      D'autres interactions (comme StatusReport ) peuvent être asynchrones.

3. Topologie du système : Connexions entre agents
Connexions directes
ControllerAgent est connecté directement à :
      RobotAgent : Pour assigner des tâches et recevoir des rapports d'état.
      EnvironmentAgent : Pour mettre à jour l'état de l'environnement et recevoir des informations.
      UIAgent : Pour fournir une interface utilisateur et recevoir des commandes utilisateur.
   
Connexions indirectes
      RobotAgent et EnvironmentAgent interagissent indirectement via le ControllerAgent .
      UIAgent sert d'interface entre l'utilisateur et le système, transmettant les commandes utilisateur au ControllerAgent .

4. Diagramme d'architecture
Votre diagramme illustre clairement les connexions entre les agents et les composants environnementaux. Voici une explication détaillée :

Composants principaux
ControllerAgent :
      Coordonne toutes les actions.
      Communique avec tous les autres agents.
      
RobotAgent :
      Reçoit des tâches du ControllerAgent.
      Exécute les tâches physiques.
      Envoie des rapports d'état au ControllerAgent.
      
UIAgent :
      Fournit une interface utilisateur pour interagir avec le système.
      Transmet les commandes utilisateur au ControllerAgent.
      
EnvironmentAgent :
      Gère l'état de l'environnement.
      Met à jour l'environnement selon les instructions du ControllerAgent.
      Envoie des informations sur l'environnement au ControllerAgent.
      
InteractionPanel et EnvironmentPanel :
      Sont des interfaces pour visualiser et interagir avec l'environnement.
      L'InteractionPanel permet aux utilisateurs d'interagir avec le robot.
      L'EnvironmentPanel affiche l'état de l'environnement.
      
Connexions
      Les flèches dans le diagramme indiquent les directions des communications :
      Les messages partent du ControllerAgent vers les autres agents (RobotAgent, EnvironmentAgent, UIAgent).
      Les rapports d'état retournent des agents subordonnés au ControllerAgent .
      
Conclusion
L'architecture que vous avez fournie respecte parfaitement les principes de GAIA. Elle met en place une structure hiérarchique centralisée , avec des règles organisationnelles claires et une topologie distribuée mais centrée autour du ControllerAgent . Le diagramme illustre efficacement les connexions entre les agents et les composants environnementaux, garantissant une communication fluide et une coordination efficace.
