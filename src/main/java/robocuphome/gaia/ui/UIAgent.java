package robocuphome.gaia.ui;

import jade.core.AID;
import jade.core.Agent;
import jade.core.behaviours.CyclicBehaviour;
import jade.lang.acl.ACLMessage;
import jade.lang.acl.MessageTemplate;
import javafx.application.Platform;

import robocuphome.gaia.interactions.InteractionProtocols;

/**
 * Agent UI pour l'intégration avec l'interface utilisateur selon GAIA
 */
public class UIAgent extends Agent {

    private HomeEnvironmentPanel environmentPanel;
    private AgentInteractionPanel interactionPanel;

    public UIAgent() {
        // Constructeur par défaut
    }

    /**
     * Définir les composants UI que cet agent va mettre à jour
     */
    public void setUIComponents(HomeEnvironmentPanel environmentPanel, AgentInteractionPanel interactionPanel) {
        this.environmentPanel = environmentPanel;
        this.interactionPanel = interactionPanel;

        // Définir les gestionnaires d'événements pour les boutons
        if (environmentPanel != null) {
            // Gestionnaire pour les déplacements du robot
            environmentPanel.setRobotMoveHandler(new HomeEnvironmentPanel.RobotMoveHandler() {
                @Override
                public void handleMove(String location) {
                    // Créer un message selon le protocole GAIA TaskAssignment
                    ACLMessage msg = new ACLMessage(ACLMessage.REQUEST);
                    msg.addReceiver(new AID("RobotAgent", AID.ISLOCALNAME));
                    msg.setContent("EXECUTE_TASK:MOVE_TO:" + location);
                    send(msg);

                    // Journaliser l'interaction
                    if (interactionPanel != null) {
                        interactionPanel.logInteraction(getLocalName(), "RobotAgent", "EXECUTE_TASK:MOVE_TO:" + location);
                    }
                }
            });

            // Gestionnaire pour les actions d'environnement
            environmentPanel.setEnvironmentHandler(new HomeEnvironmentPanel.EnvironmentHandler() {
                @Override
                public void handleAddObstacle() {
                    ACLMessage msg = new ACLMessage(ACLMessage.REQUEST);
                    msg.addReceiver(new AID("EnvironmentAgent", AID.ISLOCALNAME));
                    msg.setContent("UPDATE_ENVIRONMENT:ADD_OBSTACLE:CHAIR");
                    send(msg);

                    if (interactionPanel != null) {
                        interactionPanel.logInteraction(getLocalName(), "EnvironmentAgent", "UPDATE_ENVIRONMENT:ADD_OBSTACLE:CHAIR");
                    }
                }

                @Override
                public void handleRemoveObstacle() {
                    ACLMessage msg = new ACLMessage(ACLMessage.REQUEST);
                    msg.addReceiver(new AID("EnvironmentAgent", AID.ISLOCALNAME));
                    msg.setContent("UPDATE_ENVIRONMENT:REMOVE_OBSTACLE:CHAIR");
                    send(msg);

                    if (interactionPanel != null) {
                        interactionPanel.logInteraction(getLocalName(), "EnvironmentAgent", "UPDATE_ENVIRONMENT:REMOVE_OBSTACLE:CHAIR");
                    }
                }

                @Override
                public void handleToggleLights() {
                    ACLMessage msg = new ACLMessage(ACLMessage.REQUEST);
                    msg.addReceiver(new AID("EnvironmentAgent", AID.ISLOCALNAME));
                    msg.setContent("UPDATE_ENVIRONMENT:TOGGLE_DEVICE:LIGHTS_LIVING_ROOM");
                    send(msg);

                    if (interactionPanel != null) {
                        interactionPanel.logInteraction(getLocalName(), "EnvironmentAgent", "UPDATE_ENVIRONMENT:TOGGLE_DEVICE:LIGHTS_LIVING_ROOM");
                    }
                }
            });
        }

        // Définir le gestionnaire de commandes pour le panneau d'interaction
        if (interactionPanel != null) {
            interactionPanel.setCommandHandler(this::sendCommand);
        }
    }

    @Override
    protected void setup() {
        System.out.println("UI Agent " + getAID().getName() + " is ready.");

        // Ajout du comportement pour recevoir les messages des autres agents
        addBehaviour(new MessageReceiver());
    }

    /**
     * Envoyer une commande à un agent selon le protocole GAIA approprié
     */
    private void sendCommand(String targetAgent, String command) {
        ACLMessage msg = new ACLMessage(ACLMessage.REQUEST);
        msg.addReceiver(new AID(targetAgent, AID.ISLOCALNAME));

        // Formatage de la commande selon le protocole GAIA approprié
        if (targetAgent.equals("RobotAgent")) {
            // Utilisation du protocole TaskAssignment
            msg.setContent(command);
        } else if (targetAgent.equals("EnvironmentAgent")) {
            // Utilisation du protocole EnvironmentUpdate
            msg.setContent(command);
        } else if (targetAgent.equals("ControllerAgent")) {
            // Commande directe au contrôleur
            msg.setContent(command);
        }

        send(msg);

        // Journalisation de l'interaction
        if (interactionPanel != null) {
            interactionPanel.logInteraction(getLocalName(), targetAgent, command);
        }
    }

    /**
     * Comportement pour recevoir les messages des autres agents
     */
    private class MessageReceiver extends CyclicBehaviour {
        @Override
        public void action() {
            MessageTemplate mt = MessageTemplate.MatchAll();
            ACLMessage msg = myAgent.receive(mt);

            if (msg != null) {
                String sender = msg.getSender().getLocalName();
                String content = msg.getContent();

                // Journalisation de l'interaction
                if (interactionPanel != null) {
                    interactionPanel.logInteraction(sender, getLocalName(), content);
                }

                // Traitement du message en fonction du contenu et du protocole GAIA
                processMessage(sender, content);
            } else {
                block();
            }
        }

        private void processMessage(String sender, String content) {
            if (sender.equals("RobotAgent") && content.startsWith(InteractionProtocols.TaskAssignment.ACCEPTANCE)) {
                // Extraire la tâche acceptée
                String task = content.substring((InteractionProtocols.TaskAssignment.ACCEPTANCE + ":").length());
                if (task.equals("true")) {
                    // Mettre à jour l'interface utilisateur immédiatement
                    if (environmentPanel != null) {
                        // Obtenir la dernière commande envoyée (simplification)
                        String lastCommand = interactionPanel.getLastCommand();
                        if (lastCommand != null && lastCommand.startsWith("EXECUTE_TASK:MOVE_TO:")) {
                            String location = lastCommand.substring("EXECUTE_TASK:MOVE_TO:".length());
                            environmentPanel.updateRobotPosition(location);
                        }
                    }
                }
            }
            // Traitement des mises à jour de statut du robot selon le protocole StatusReport
            if (sender.equals("RobotAgent") && content.contains(InteractionProtocols.StatusReport.CURRENT_LOCATION)) {
                processRobotStatus(content);
            }
            // Traitement des mises à jour d'environnement selon le protocole EnvironmentUpdate
            else if (sender.equals("EnvironmentAgent") && content.startsWith("OBSTACLES:")) {
                processEnvironmentStatus(content);
            }
            // Traitement des mises à jour générales du contrôleur
            else if (content.startsWith("STATUS_UPDATE:")) {
                processStatusUpdate(content);
            }
        }

        private void processRobotStatus(String content) {
            // Analyse du statut du robot selon le protocole GAIA
            String location = "";
            String task = "";
            int battery = 100;

            String[] parts = content.split(";");
            for (String part : parts) {
                if (part.startsWith(InteractionProtocols.StatusReport.CURRENT_LOCATION + ":")) {
                    location = part.substring((InteractionProtocols.StatusReport.CURRENT_LOCATION + ":").length());
                } else if (part.startsWith(InteractionProtocols.StatusReport.CURRENT_TASK + ":")) {
                    task = part.substring((InteractionProtocols.StatusReport.CURRENT_TASK + ":").length());
                } else if (part.startsWith(InteractionProtocols.StatusReport.BATTERY_LEVEL + ":")) {
                    try {
                        battery = Integer.parseInt(part.substring((InteractionProtocols.StatusReport.BATTERY_LEVEL + ":").length()));
                    } catch (NumberFormatException e) {
                        battery = 0;
                    }
                }
            }

            // Mise à jour de l'interface utilisateur
            if (environmentPanel != null) {
                environmentPanel.updateRobotStatus(location, task, battery);
            }
        }

        private void processEnvironmentStatus(String content) {
            // Analyse du statut de l'environnement
            String obstacles = "None";
            String devices = "All Off";

            String[] parts = content.split(";");
            for (String part : parts) {
                if (part.startsWith("OBSTACLES:")) {
                    obstacles = part.substring("OBSTACLES:".length());
                    if (obstacles.isEmpty() || obstacles.equals(",")) {
                        obstacles = "None";
                    }
                } else if (part.startsWith("DEVICES:")) {
                    devices = part.substring("DEVICES:".length());
                    if (devices.isEmpty() || devices.equals(",")) {
                        devices = "All Off";
                    }
                }
            }

            // Mise à jour de l'interface utilisateur
            if (environmentPanel != null) {
                environmentPanel.updateEnvironmentStatus(obstacles, devices);
            }
        }

        private void processStatusUpdate(String content) {
            // Traitement des mises à jour générales du contrôleur
            String statusContent = content.substring("STATUS_UPDATE:".length());
            String[] agentStatuses = statusContent.split(";");

            for (String agentStatus : agentStatuses) {
                if (agentStatus.contains("=")) {
                    String[] agentAndStatus = agentStatus.split("=", 2);
                    String agent = agentAndStatus[0];
                    String status = agentAndStatus[1];

                    // Mise à jour de l'interface utilisateur en fonction du type d'agent
                    if (agent.equals("RobotAgent") && status.contains(InteractionProtocols.StatusReport.CURRENT_LOCATION)) {
                        processRobotStatus(status);
                    } else if (agent.equals("EnvironmentAgent") && status.startsWith("OBSTACLES:")) {
                        processEnvironmentStatus(status);
                    }
                }
            }
        }
    }
}
