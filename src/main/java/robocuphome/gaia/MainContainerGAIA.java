package robocuphome.gaia;

import jade.core.Profile;
import jade.core.ProfileImpl;
import jade.core.Runtime;
import jade.util.ExtendedProperties;
import jade.util.leap.Properties;
import jade.wrapper.AgentContainer;
import jade.wrapper.AgentController;
import jade.wrapper.StaleProxyException;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.SplitPane;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import robocuphome.gaia.ui.AgentInteractionPanel;
import robocuphome.gaia.ui.HomeEnvironmentPanel;
import robocuphome.gaia.ui.UIAgent;

public class MainContainerGAIA extends Application {

    private AgentContainer mainContainer;
    private HomeEnvironmentPanel environmentPanel;
    private AgentInteractionPanel interactionPanel;
    private UIAgent uiAgent;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        // Créer les composants UI
        setupUI(primaryStage);

        // Initialiser la plateforme JADE dans un thread séparé
        new Thread(() -> {
            initializeJadePlatform();
        }).start();

        primaryStage.setOnCloseRequest(e -> {
            if (mainContainer != null) {
                try {
                    mainContainer.kill();
                } catch (StaleProxyException ex) {
                    ex.printStackTrace();
                }
            }
            Platform.exit();
            System.exit(0);
        });
    }

    private void setupUI(Stage primaryStage) {
        // Créer le layout principal
        BorderPane root = new BorderPane();

        // Créer le panneau d'environnement
        environmentPanel = new HomeEnvironmentPanel();

        // Créer le panneau d'interaction
        interactionPanel = new AgentInteractionPanel();

        // Créer un SplitPane pour diviser l'UI
        SplitPane splitPane = new SplitPane();
        splitPane.getItems().addAll(environmentPanel, interactionPanel);
        splitPane.setDividerPositions(0.7);

        root.setCenter(splitPane);

        Scene scene = new Scene(root, 1200, 800);
        primaryStage.setTitle("RoboCupHome Simulation (GAIA)");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void initializeJadePlatform() {
        try {
            // Obtenir le runtime JADE
            Runtime runtime = Runtime.instance();

            // Créer un profil pour le conteneur principal
            Properties props = new ExtendedProperties();
            props.setProperty(Profile.GUI, "true"); // Activer l'interface JADE
            props.setProperty(Profile.MAIN, "true"); // C'est le conteneur principal
            props.setProperty(Profile.CONTAINER_NAME, "RoboCupHome-GAIA-Main");

            ProfileImpl profile = new ProfileImpl(props);

            // Créer le conteneur principal
            mainContainer = runtime.createMainContainer(profile);

            // Créer et démarrer les agents
            createAgents();

            // Journaliser l'initialisation
            Platform.runLater(() -> {
                interactionPanel.logInteraction("System", "All", "JADE platform initialized successfully");
            });

        } catch (Exception e) {
            Platform.runLater(() -> {
                interactionPanel.logInteraction("System", "All", "Error initializing JADE platform: " + e.getMessage());
            });
            e.printStackTrace();
        }
    }

    private void createAgents() {
        try {
            // Créer l'agent UI en premier
            uiAgent = new UIAgent();
            AgentController uiAgentController = mainContainer.acceptNewAgent(
                    "UIAgent",
                    uiAgent);
            uiAgentController.start();

            // Connecter les composants UI à l'agent UI
            Platform.runLater(() -> {
                uiAgent.setUIComponents(environmentPanel, interactionPanel);
                interactionPanel.logInteraction("System", "All", "UI Agent created and started");
            });

            // Créer l'agent contrôleur central
            AgentController centralController = mainContainer.createNewAgent(
                    "ControllerAgent",
                    "robocuphome.gaia.agents.ControllerAgent",
                    null);
            centralController.start();
            Platform.runLater(() -> {
                interactionPanel.logInteraction("System", "All", "Controller Agent created and started");
            });

            // Créer l'agent robot
            AgentController robotAgent = mainContainer.createNewAgent(
                    "RobotAgent",
                    "robocuphome.gaia.agents.RobotAgent",
                    null);
            robotAgent.start();
            Platform.runLater(() -> {
                interactionPanel.logInteraction("System", "All", "Robot Agent created and started");
            });

            // Créer l'agent environnement
            AgentController environmentAgent = mainContainer.createNewAgent(
                    "EnvironmentAgent",
                    "robocuphome.gaia.agents.EnvironmentAgent",
                    null);
            environmentAgent.start();
            Platform.runLater(() -> {
                interactionPanel.logInteraction("System", "All", "Environment Agent created and started");
            });

        } catch (StaleProxyException e) {
            Platform.runLater(() -> {
                interactionPanel.logInteraction("System", "All", "Error creating agents: " + e.getMessage());
            });
            e.printStackTrace();
        }
    }
}
