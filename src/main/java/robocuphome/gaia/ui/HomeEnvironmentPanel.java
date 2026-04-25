package robocuphome.gaia.ui;

import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;

import java.util.HashMap;
import java.util.Map;

/**
 * Main UI component for the RoboCupHome simulation
 * This class provides the visual representation of the home environment
 */
public class HomeEnvironmentPanel extends BorderPane {

    private GridPane environmentGrid;
    private Map<String, Rectangle> rooms;
    private Circle robotCircle;
    private Map<String, Circle> objects;
    private Map<String, Label> deviceLabels;

    // Environment dimensions
    private static final int GRID_SIZE = 20;
    private static final int CELL_SIZE = 30;

    public interface RobotMoveHandler {
        void handleMove(String location);
    }

    public interface EnvironmentHandler {
        void handleAddObstacle();
        void handleRemoveObstacle();
        void handleToggleLights();
    }

    // Ajoutez ces variables membres
    private RobotMoveHandler robotMoveHandler;
    private EnvironmentHandler environmentHandler;

    // Room coordinates and dimensions
    private static final int[][] ROOM_COORDS = {
            {1, 1, 8, 8},    // Living Room
            {10, 1, 8, 5},   // Kitchen
            {1, 10, 8, 8},   // Bedroom
            {10, 7, 8, 5}    // Bathroom
    };

    // Room colors
    private static final Color[] ROOM_COLORS = {
            Color.LIGHTBLUE,
            Color.LIGHTGREEN,
            Color.LIGHTYELLOW,
            Color.LIGHTPINK
    };

    // Room names
    private static final String[] ROOM_NAMES = {
            "LIVING_ROOM",
            "KITCHEN",
            "BEDROOM",
            "BATHROOM"
    };

    public HomeEnvironmentPanel() {
        setupUI();
    }

    private void setupUI() {
        // Create the environment grid
        environmentGrid = new GridPane();
        environmentGrid.setPadding(new Insets(10));
        environmentGrid.setHgap(1);
        environmentGrid.setVgap(1);

        // Create background grid cells
        for (int row = 0; row < GRID_SIZE; row++) {
            for (int col = 0; col < GRID_SIZE; col++) {
                Rectangle cell = new Rectangle(CELL_SIZE, CELL_SIZE);
                cell.setFill(Color.WHITE);
                cell.setStroke(Color.LIGHTGRAY);
                environmentGrid.add(cell, col, row);
            }
        }

        // Create rooms
        rooms = new HashMap<>();
        for (int i = 0; i < ROOM_NAMES.length; i++) {
            int[] coords = ROOM_COORDS[i];
            Rectangle room = createRoom(coords[0], coords[1], coords[2], coords[3], ROOM_COLORS[i]);
            rooms.put(ROOM_NAMES[i], room);

            // Add room label
            Label roomLabel = new Label(ROOM_NAMES[i].replace("_", " "));
            roomLabel.setTextFill(Color.DARKBLUE);
            environmentGrid.add(roomLabel, coords[0] + 1, coords[1] + 1);
        }

        // Create robot
        robotCircle = new Circle(CELL_SIZE / 2 - 2);
        robotCircle.setFill(Color.RED);
        robotCircle.setStroke(Color.BLACK);
        GridPane.setMargin(robotCircle, new Insets(5));
        environmentGrid.add(robotCircle, 5, 5);

        // Create objects
        objects = new HashMap<>();

        // Create device labels
        deviceLabels = new HashMap<>();

        // Add the environment grid to the center
        setCenter(environmentGrid);

        // Add control panel to the right
        VBox controlPanel = createControlPanel();
        setRight(controlPanel);

        // Add status panel to the bottom
        HBox statusPanel = createStatusPanel();
        setBottom(statusPanel);
    }

    private Rectangle createRoom(int col, int row, int width, int height, Color color) {
        Rectangle room = new Rectangle(width * CELL_SIZE, height * CELL_SIZE);
        room.setFill(color);
        room.setStroke(Color.BLACK);
        room.setOpacity(0.5);
        GridPane.setColumnSpan(room, width);
        GridPane.setRowSpan(room, height);
        environmentGrid.add(room, col, row);
        return room;
    }

    private VBox createControlPanel() {
        VBox panel = new VBox(10);
        panel.setPadding(new Insets(10));
        panel.setBackground(new Background(new BackgroundFill(Color.LIGHTGRAY, CornerRadii.EMPTY, Insets.EMPTY)));
        panel.setPrefWidth(200);

        Label title = new Label("Control Panel");
        title.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");

        // Robot control section
        TitledPane robotControl = new TitledPane();
        robotControl.setText("Robot Control");

        VBox robotControlContent = new VBox(5);
        Button moveToLivingRoom = new Button("Move to Living Room");
        Button moveToKitchen = new Button("Move to Kitchen");
        Button moveToBedroom = new Button("Move to Bedroom");
        Button moveToBathroom = new Button("Move to Bathroom");

        robotControlContent.getChildren().addAll(
                moveToLivingRoom, moveToKitchen, moveToBedroom, moveToBathroom
        );
        robotControl.setContent(robotControlContent);

        // Environment control section
        TitledPane environmentControl = new TitledPane();
        environmentControl.setText("Environment Control");

        VBox environmentControlContent = new VBox(5);
        Button addObstacle = new Button("Add Obstacle");
        Button removeObstacle = new Button("Remove Obstacle");
        Button toggleLights = new Button("Toggle Lights");

        environmentControlContent.getChildren().addAll(
                addObstacle, removeObstacle, toggleLights
        );
        environmentControl.setContent(environmentControlContent);

        moveToLivingRoom.setOnAction(e -> {
            if (robotMoveHandler != null) {
                robotMoveHandler.handleMove("LIVING_ROOM");
            }
        });

        moveToKitchen.setOnAction(e -> {
            if (robotMoveHandler != null) {
                robotMoveHandler.handleMove("KITCHEN");
            }
        });

        moveToBedroom.setOnAction(e -> {
            if (robotMoveHandler != null) {
                robotMoveHandler.handleMove("BEDROOM");
            }
        });

        moveToBathroom.setOnAction(e -> {
            if (robotMoveHandler != null) {
                robotMoveHandler.handleMove("BATHROOM");
            }
        });

        // Gestionnaires pour les boutons d'environnement
        addObstacle.setOnAction(e -> {
            if (environmentHandler != null) {
                environmentHandler.handleAddObstacle();
            }
        });

        removeObstacle.setOnAction(e -> {
            if (environmentHandler != null) {
                environmentHandler.handleRemoveObstacle();
            }
        });

        toggleLights.setOnAction(e -> {
            if (environmentHandler != null) {
                environmentHandler.handleToggleLights();
            }
        });

        // Add all components to the panel
        panel.getChildren().addAll(
                title, robotControl, environmentControl
        );

        return panel;
    }

    private HBox createStatusPanel() {
        HBox panel = new HBox(10);
        panel.setPadding(new Insets(10));
        panel.setBackground(new Background(new BackgroundFill(Color.LIGHTGRAY, CornerRadii.EMPTY, Insets.EMPTY)));
        panel.setPrefHeight(80);

        VBox robotStatus = new VBox(5);
        Label robotTitle = new Label("Robot Status");
        robotTitle.setStyle("-fx-font-weight: bold;");
        Label robotLocation = new Label("Location: Living Room");
        Label robotTask = new Label("Task: Idle");
        Label robotBattery = new Label("Battery: 100%");
        robotStatus.getChildren().addAll(robotTitle, robotLocation, robotTask, robotBattery);

        VBox environmentStatus = new VBox(5);
        Label environmentTitle = new Label("Environment Status");
        environmentTitle.setStyle("-fx-font-weight: bold;");
        Label obstaclesLabel = new Label("Obstacles: None");
        Label devicesLabel = new Label("Devices: All Off");
        environmentStatus.getChildren().addAll(environmentTitle, obstaclesLabel, devicesLabel);

        panel.getChildren().addAll(robotStatus, environmentStatus);

        return panel;
    }

    /**
     * Update the robot position on the UI
     */
    public void updateRobotPosition(String room) {
        Platform.runLater(() -> {
            try {
                // Remove robot from current position
                environmentGrid.getChildren().remove(robotCircle);

                // Calculate new position based on room
                int[] newPos = getRoomCenter(room);

                // Add robot at new position
                environmentGrid.add(robotCircle, newPos[0], newPos[1]);

                System.out.println("Robot moved to: " + room + " at position: " + newPos[0] + "," + newPos[1]);
            } catch (Exception e) {
                System.err.println("Error updating robot position: " + e.getMessage());
                e.printStackTrace();
            }
        });
    }

    /**
     * Update robot status on the UI
     */
    public void updateRobotStatus(String location, String task, int battery) {
        Platform.runLater(() -> {
            HBox statusPanel = (HBox) getBottom();
            VBox robotStatus = (VBox) statusPanel.getChildren().get(0);

            Label locationLabel = (Label) robotStatus.getChildren().get(1);
            Label taskLabel = (Label) robotStatus.getChildren().get(2);
            Label batteryLabel = (Label) robotStatus.getChildren().get(3);

            locationLabel.setText("Location: " + location.replace("_", " "));
            taskLabel.setText("Task: " + task);
            batteryLabel.setText("Battery: " + battery + "%");

            // Update robot position on the map
            updateRobotPosition(location);
        });
    }

    /**
     * Update environment status on the UI
     */
    public void updateEnvironmentStatus(String obstacles, String devices) {
        Platform.runLater(() -> {
            HBox statusPanel = (HBox) getBottom();
            VBox environmentStatus = (VBox) statusPanel.getChildren().get(1);

            Label obstaclesLabel = (Label) environmentStatus.getChildren().get(1);
            Label devicesLabel = (Label) environmentStatus.getChildren().get(2);

            obstaclesLabel.setText("Obstacles: " + obstacles);
            devicesLabel.setText("Devices: " + devices);
        });
    }

    /**
     * Add an object to the environment
     */
    public void addObject(String name, String room, Color color) {
        Platform.runLater(() -> {
            // Create object circle
            Circle objectCircle = new Circle(CELL_SIZE / 3);
            objectCircle.setFill(color);
            objectCircle.setStroke(Color.BLACK);

            // Calculate position
            int[] pos = getRoomPosition(room);

            // Add to grid
            environmentGrid.add(objectCircle, pos[0], pos[1]);
            objects.put(name, objectCircle);

            // Add label
            Label objectLabel = new Label(name);
            objectLabel.setTextFill(Color.BLACK);
            objectLabel.setStyle("-fx-font-size: 8px;");
            environmentGrid.add(objectLabel, pos[0], pos[1] + 1);
        });
    }

    /**
     * Move an object to a new room
     */
    public void moveObject(String name, String room) {
        Platform.runLater(() -> {
            if (objects.containsKey(name)) {
                Circle objectCircle = objects.get(name);

                // Remove from current position
                environmentGrid.getChildren().remove(objectCircle);

                // Calculate new position
                int[] pos = getRoomPosition(room);

                // Add to new position
                environmentGrid.add(objectCircle, pos[0], pos[1]);
            }
        });
    }

    /**
     * Toggle a device status
     */
    public void toggleDevice(String device, boolean status) {
        Platform.runLater(() -> {
            if (!deviceLabels.containsKey(device)) {
                // Create new device label
                Label deviceLabel = new Label(device + ": " + (status ? "ON" : "OFF"));
                deviceLabel.setTextFill(status ? Color.GREEN : Color.RED);

                // Add to appropriate room
                String room = getDeviceRoom(device);
                int[] pos = getRoomPosition(room);

                environmentGrid.add(deviceLabel, pos[0] + 2, pos[1] + 2);
                deviceLabels.put(device, deviceLabel);
            } else {
                // Update existing label
                Label deviceLabel = deviceLabels.get(device);
                deviceLabel.setText(device + ": " + (status ? "ON" : "OFF"));
                deviceLabel.setTextFill(status ? Color.GREEN : Color.RED);
            }
        });
    }

    /**
     * Get the center coordinates of a room
     */
    private int[] getRoomCenter(String roomName) {
        for (int i = 0; i < ROOM_NAMES.length; i++) {
            if (ROOM_NAMES[i].equals(roomName)) {
                int[] coords = ROOM_COORDS[i];
                return new int[] {
                        coords[0] + coords[2] / 2,
                        coords[1] + coords[3] / 2
                };
            }
        }
        return new int[] {5, 5}; // Default position
    }

    /**
     * Get a random position within a room
     */
    private int[] getRoomPosition(String roomName) {
        for (int i = 0; i < ROOM_NAMES.length; i++) {
            if (ROOM_NAMES[i].equals(roomName)) {
                int[] coords = ROOM_COORDS[i];
                return new int[] {
                        coords[0] + (int)(Math.random() * (coords[2] - 2)) + 1,
                        coords[1] + (int)(Math.random() * (coords[3] - 2)) + 1
                };
            }
        }
        return new int[] {5, 5}; // Default position
    }

    /**
     * Determine which room a device belongs to based on its name
     */
    private String getDeviceRoom(String device) {
        if (device.contains("LIVING_ROOM")) {
            return "LIVING_ROOM";
        } else if (device.contains("KITCHEN")) {
            return "KITCHEN";
        } else if (device.contains("BEDROOM")) {
            return "BEDROOM";
        } else if (device.contains("BATHROOM")) {
            return "BATHROOM";
        }
        return "LIVING_ROOM"; // Default
    }


    // Ajoutez ces méthodes pour définir les gestionnaires
    public void setRobotMoveHandler(RobotMoveHandler handler) {
        this.robotMoveHandler = handler;
    }

    public void setEnvironmentHandler(EnvironmentHandler handler) {
        this.environmentHandler = handler;
    }

}
