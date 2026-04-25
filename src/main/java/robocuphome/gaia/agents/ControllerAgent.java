package robocuphome.gaia.agents;

import jade.core.Agent;
import jade.core.behaviours.CyclicBehaviour;
import jade.core.behaviours.TickerBehaviour;
import jade.domain.DFService;
import jade.domain.FIPAException;
import jade.domain.FIPAAgentManagement.DFAgentDescription;
import jade.domain.FIPAAgentManagement.ServiceDescription;
import jade.lang.acl.ACLMessage;
import jade.lang.acl.MessageTemplate;

import robocuphome.gaia.roles.ControllerRole;
import robocuphome.gaia.interactions.InteractionProtocols;

/**
 * Implémentation de l'agent Contrôleur selon la méthodologie GAIA
 */
public class ControllerAgent extends Agent implements ControllerRole {

    // Attributs pour stocker l'état de l'agent
    private boolean systemOperational = false;
    private java.util.Map<String, String> agentStatuses = new java.util.HashMap<>();

    @Override
    protected void setup() {
        System.out.println("Controller Agent " + getAID().getName() + " is ready.");

        // Enregistrement des services selon GAIA
        registerServices();

        // Initialisation des comportements selon les responsabilités GAIA
        addBehaviour(new StatusMonitorBehaviour(this, 1000));
        addBehaviour(new TaskAssignmentBehaviour());
        addBehaviour(new SystemCoordinationBehaviour());

        // Initialisation du système
        systemOperational = true;
    }

    private void registerServices() {
        DFAgentDescription dfd = new DFAgentDescription();
        dfd.setName(getAID());

        ServiceDescription sd = new ServiceDescription();
        sd.setType("controller");
        sd.setName("GAIA-RoboCupHome-Controller");
        dfd.addServices(sd);

        try {
            DFService.register(this, dfd);
        } catch (FIPAException fe) {
            fe.printStackTrace();
        }
    }

    // Implémentation des méthodes de l'interface ControllerRole

    @Override
    public void coordinateAgents() {
        // Logique de coordination des agents
        System.out.println("Coordinating agents...");
    }

    @Override
    public void assignTasks() {
        // Logique d'assignation des tâches
        System.out.println("Assigning tasks...");
    }

    @Override
    public void monitorSystem() {
        // Logique de surveillance du système
        System.out.println("Monitoring system...");
    }

    @Override
    public boolean canCommandAgent(String agentId) {
        // Vérification des permissions selon GAIA
        return true; // Le contrôleur peut commander tous les agents
    }

    @Override
    public boolean canAccessAllData() {
        // Vérification des permissions selon GAIA
        return true; // Le contrôleur a accès à toutes les données
    }

    @Override
    public void processStatusUpdates() {
        // Traitement des mises à jour de statut
        System.out.println("Processing status updates...");
    }

    @Override
    public void makeDecisions() {
        // Prise de décisions
        System.out.println("Making decisions...");
    }

    // Comportements JADE correspondant aux activités GAIA

    private class StatusMonitorBehaviour extends TickerBehaviour {
        public StatusMonitorBehaviour(Agent a, long period) {
            super(a, period);
        }

        @Override
        protected void onTick() {
            monitorSystem();
            processStatusUpdates();
        }
    }

    private class TaskAssignmentBehaviour extends CyclicBehaviour {
        @Override
        public void action() {
            // Utilisation du protocole d'interaction GAIA pour l'assignation de tâches
            MessageTemplate mt = MessageTemplate.MatchPerformative(ACLMessage.REQUEST);
            ACLMessage msg = myAgent.receive(mt);

            if (msg != null) {
                String content = msg.getContent();
                String sender = msg.getSender().getLocalName();

                // Traitement selon le protocole GAIA
                if (canCommandAgent(sender)) {
                    assignTasks();

                    ACLMessage reply = msg.createReply();
                    reply.setPerformative(ACLMessage.INFORM);
                    reply.setContent(InteractionProtocols.TaskAssignment.ACCEPTANCE + ":true");
                    myAgent.send(reply);
                }
            } else {
                block();
            }
        }
    }

    private class SystemCoordinationBehaviour extends CyclicBehaviour {
        @Override
        public void action() {
            // Coordination du système selon GAIA
            if (systemOperational) {
                coordinateAgents();
                makeDecisions();
            }

            // Pause pour éviter une utilisation excessive du CPU
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}