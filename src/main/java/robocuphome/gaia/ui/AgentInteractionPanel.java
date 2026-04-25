package robocuphome.gaia.ui;

import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;

import java.util.ArrayList;
import java.util.List;

/**
 * Agent Interaction Panel for the RoboCupHome simulation
 * This class provides a UI component to display and log agent interactions
 */
public class AgentInteractionPanel extends VBox {

    private TextArea interactionLog;
    private ListView<String> activeTasksList;
    private ComboBox<String> agentSelector;
    private Button sendCommandButton;
    private TextField commandInput;
    private String lastCommand;

    // Maximum number of log entries to keep
    private static final int MAX_LOG_ENTRIES = 100;
    private List<String> logEntries;

    public AgentInteractionPanel() {
        setPadding(new Insets(10));
        setSpacing(10);

        logEntries = new ArrayList<>();

        setupUI();
    }

    private void setupUI() {
        // Create title
        Label title = new Label("Agent Interactions");
        title.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");

        // Create interaction log
        Label logLabel = new Label("Interaction Log:");
        interactionLog = new TextArea();
        interactionLog.setEditable(false);
        interactionLog.setPrefHeight(200);

        // Create active tasks list
        Label tasksLabel = new Label("Active Tasks:");
        activeTasksList = new ListView<>();
        activeTasksList.setPrefHeight(150);

        // Create command input section
        Label commandLabel = new Label("Send Command:");

        HBox commandBox = new HBox(10);
        agentSelector = new ComboBox<>();
        agentSelector.getItems().addAll("CentralController", "RobotAgent", "EnvironmentAgent");
        agentSelector.setValue("RobotAgent");

        commandInput = new TextField();
        commandInput.setPromptText("Enter command...");
        commandInput.setPrefWidth(300);

        sendCommandButton = new Button("Send");

        commandBox.getChildren().addAll(agentSelector, commandInput, sendCommandButton);

        // Add all components to the panel
        getChildren().addAll(
                title,
                logLabel, interactionLog,
                tasksLabel, activeTasksList,
                commandLabel, commandBox
        );
    }

    /**
     * Log an agent interaction
     */
    public void logInteraction(String sender, String receiver, String message) {
        Platform.runLater(() -> {
            String timestamp = String.format("%tT", System.currentTimeMillis());
            String logEntry = String.format("[%s] %s → %s: %s", timestamp, sender, receiver, message);

            // Add to log entries list
            logEntries.add(logEntry);

            // Trim if exceeds maximum
            if (logEntries.size() > MAX_LOG_ENTRIES) {
                logEntries.remove(0);
            }

            // Update text area
            StringBuilder logText = new StringBuilder();
            for (String entry : logEntries) {
                logText.append(entry).append("\n");
            }

            interactionLog.setText(logText.toString());
            interactionLog.setScrollTop(Double.MAX_VALUE); // Scroll to bottom
        });
    }

    /**
     * Update the active tasks list
     */
    public void updateActiveTasks(List<String> tasks) {
        Platform.runLater(() -> {
            activeTasksList.getItems().clear();
            activeTasksList.getItems().addAll(tasks);
        });
    }

    /**
     * Set the command input handler
     */
    public void setCommandHandler(CommandHandler handler) {
        sendCommandButton.setOnAction(e -> {
            String agent = agentSelector.getValue();
            String command = commandInput.getText();

            if (command != null && !command.trim().isEmpty()) {
                lastCommand = command; // Stocker la dernière commande
                handler.handleCommand(agent, command);
                commandInput.clear();
            }
        });

        // Aussi gérer la touche Entrée
        commandInput.setOnAction(e -> {
            String agent = agentSelector.getValue();
            String command = commandInput.getText();

            if (command != null && !command.trim().isEmpty()) {
                lastCommand = command; // Stocker la dernière commande
                handler.handleCommand(agent, command);
                commandInput.clear();
            }
        });
    }

    // Ajoutez cette méthode pour récupérer la dernière commande
    public String getLastCommand() {
        return lastCommand;
    }

    /**
     * Interface for command handling
     */
    public interface CommandHandler {
        void handleCommand(String targetAgent, String command);
    }
}
