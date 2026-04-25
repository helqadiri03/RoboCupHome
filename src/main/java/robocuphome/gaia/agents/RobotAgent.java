package robocuphome.gaia.agents;

import jade.core.AID;
import jade.core.Agent;
import jade.core.behaviours.CyclicBehaviour;
import jade.core.behaviours.TickerBehaviour;
import jade.domain.DFService;
import jade.domain.FIPAException;
import jade.domain.FIPAAgentManagement.DFAgentDescription;
import jade.domain.FIPAAgentManagement.ServiceDescription;
import jade.lang.acl.ACLMessage;
import jade.lang.acl.MessageTemplate;

import robocuphome.gaia.roles.RobotRole;
import robocuphome.gaia.interactions.InteractionProtocols;

import java.util.ArrayList;
import java.util.List;

/**
 * Implémentation de l'agent Robot selon la méthodologie GAIA
 */
public class RobotAgent extends Agent implements RobotRole {

    // Attributs pour stocker l'état de l'agent selon GAIA
    private String currentLocation = "LIVING_ROOM";
    private String currentTask = "IDLE";
    private int batteryLevel = 100;
    private List<String> taskQueue = new ArrayList<>();

    @Override
    protected void setup() {
        System.out.println("Robot Agent " + getAID().getName() + " is ready.");

        // Enregistrement des services selon GAIA
        registerServices();

        // Initialisation des comportements selon les responsabilités GAIA
        addBehaviour(new TaskExecutionBehaviour());
        addBehaviour(new BatteryManagementBehaviour(this, 10000));
        addBehaviour(new StatusReportingBehaviour(this, 3000));
    }

    private void registerServices() {
        DFAgentDescription dfd = new DFAgentDescription();
        dfd.setName(getAID());

        ServiceDescription sd = new ServiceDescription();
        sd.setType("robot");
        sd.setName("GAIA-RoboCupHome-Robot");
        dfd.addServices(sd);

        try {
            DFService.register(this, dfd);
        } catch (FIPAException fe) {
            fe.printStackTrace();
        }
    }

    // Implémentation des méthodes de l'interface RobotRole

    @Override
    public void moveToLocation(String location) {
        System.out.println("Robot moving to: " + location);
        currentLocation = location;
        currentTask = "MOVING";

        // Simulation du temps de déplacement
        new Thread(() -> {
            try {
                Thread.sleep(2000);
                currentTask = "IDLE";
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();
    }

    @Override
    public void performTask(String task) {
        System.out.println("Robot performing task: " + task);
        currentTask = task;

        // Simulation du temps d'exécution de la tâche
        new Thread(() -> {
            try {
                Thread.sleep(3000);
                currentTask = "IDLE";
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();
    }

    @Override
    public void manageBattery() {
        // Gestion de la batterie
        if (currentTask.equals("IDLE")) {
            batteryLevel -= 1;
        } else {
            batteryLevel -= 5;
        }

        if (batteryLevel < 0) {
            batteryLevel = 0;
        }

        // Si batterie faible, aller à la station de recharge
        if (batteryLevel < 20 && !currentTask.equals("CHARGING") && !currentLocation.equals("CHARGING_STATION")) {
            taskQueue.clear();
            moveToLocation("CHARGING_STATION");
            currentTask = "CHARGING";
        }

        // Recharge si à la station
        if (currentLocation.equals("CHARGING_STATION")) {
            batteryLevel += 10;
            if (batteryLevel > 100) {
                batteryLevel = 100;
                currentTask = "IDLE";
            }
        }
    }

    @Override
    public boolean canAccessLocation(String location) {
        // Vérification des permissions selon GAIA
        return true; // Simplification: le robot peut accéder à toutes les locations
    }

    @Override
    public boolean hasEnoughBattery(int requiredLevel) {
        return batteryLevel >= requiredLevel;
    }

    @Override
    public void updateStatus() {
        // Mise à jour du statut interne
        System.out.println("Robot status: Location=" + currentLocation +
                ", Task=" + currentTask +
                ", Battery=" + batteryLevel);
    }

    @Override
    public void reportPosition() {
        // Rapport de position au contrôleur
        ACLMessage msg = new ACLMessage(ACLMessage.INFORM);
        msg.addReceiver(new AID("ControllerAgent", AID.ISLOCALNAME));
        msg.setContent(InteractionProtocols.StatusReport.CURRENT_LOCATION + ":" + currentLocation);
        send(msg);
    }

    // Comportements JADE correspondant aux activités GAIA

    private class TaskExecutionBehaviour extends CyclicBehaviour {
        @Override
        public void action() {
            // Utilisation du protocole d'interaction GAIA pour l'exécution de tâches
            MessageTemplate mt = MessageTemplate.MatchPerformative(ACLMessage.REQUEST);
            ACLMessage msg = myAgent.receive(mt);

            if (msg != null) {
                String content = msg.getContent();

                // Traitement selon le protocole GAIA
                if (content.startsWith("EXECUTE_TASK:")) {
                    String task = content.substring("EXECUTE_TASK:".length());

                    // Vérification des permissions selon GAIA
                    if (task.startsWith("MOVE_TO:")) {
                        String location = task.substring("MOVE_TO:".length());
                        if (canAccessLocation(location) && hasEnoughBattery(30)) {
                            moveToLocation(location);

                            // Réponse selon le protocole GAIA
                            ACLMessage reply = msg.createReply();
                            reply.setPerformative(ACLMessage.INFORM);
                            reply.setContent(InteractionProtocols.TaskAssignment.ACCEPTANCE + ":true");
                            myAgent.send(reply);

                            // Envoyer immédiatement une mise à jour de statut
                            ACLMessage statusUpdate = new ACLMessage(ACLMessage.INFORM);
                            statusUpdate.addReceiver(new AID("UIAgent", AID.ISLOCALNAME));
                            statusUpdate.setContent(
                                    InteractionProtocols.StatusReport.CURRENT_LOCATION + ":" + currentLocation + ";" +
                                            InteractionProtocols.StatusReport.CURRENT_TASK + ":" + currentTask + ";" +
                                            InteractionProtocols.StatusReport.BATTERY_LEVEL + ":" + batteryLevel
                            );
                            myAgent.send(statusUpdate);
                        }
                    } else {
                        performTask(task);

                        // Réponse selon le protocole GAIA
                        ACLMessage reply = msg.createReply();
                        reply.setPerformative(ACLMessage.INFORM);
                        reply.setContent(InteractionProtocols.TaskAssignment.ACCEPTANCE + ":true");
                        myAgent.send(reply);
                    }
                }
            } else {
                block();
            }
        }
    }

    private class BatteryManagementBehaviour extends TickerBehaviour {
        public BatteryManagementBehaviour(Agent a, long period) {
            super(a, period);
        }

        @Override
        protected void onTick() {
            manageBattery();
            updateStatus();
        }
    }

    private class StatusReportingBehaviour extends TickerBehaviour {
        public StatusReportingBehaviour(Agent a, long period) {
            super(a, period);
        }

        @Override
        protected void onTick() {
            // Rapport de statut selon le protocole GAIA
            ACLMessage msg = new ACLMessage(ACLMessage.INFORM);
            msg.addReceiver(new AID("ControllerAgent", AID.ISLOCALNAME));

            String status = InteractionProtocols.StatusReport.CURRENT_LOCATION + ":" + currentLocation + ";" +
                    InteractionProtocols.StatusReport.CURRENT_TASK + ":" + currentTask + ";" +
                    InteractionProtocols.StatusReport.BATTERY_LEVEL + ":" + batteryLevel;

            msg.setContent(status);
            myAgent.send(msg);

            reportPosition();
        }
    }
}
