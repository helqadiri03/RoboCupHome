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

import robocuphome.gaia.roles.EnvironmentRole;
import robocuphome.gaia.interactions.InteractionProtocols;

import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;

/**
 * Implémentation de l'agent Environnement selon la méthodologie GAIA
 */
public class EnvironmentAgent extends Agent implements EnvironmentRole {

    // Attributs pour stocker l'état de l'environnement selon GAIA
    private Map<String, List<String>> roomContents = new HashMap<>();
    private List<String> obstacles = new ArrayList<>();
    private Map<String, String> objectLocations = new HashMap<>();
    private Map<String, Boolean> deviceStatus = new HashMap<>();

    @Override
    protected void setup() {
        System.out.println("Environment Agent " + getAID().getName() + " is ready.");

        // Initialisation de l'environnement
        initializeEnvironment();

        // Enregistrement des services selon GAIA
        registerServices();

        // Initialisation des comportements selon les responsabilités GAIA
        addBehaviour(new EnvironmentUpdateBehaviour());
        addBehaviour(new EnvironmentSimulationBehaviour(this, 8000));
        addBehaviour(new StatusReportingBehaviour(this, 5000));
    }

    private void initializeEnvironment() {
        // Initialisation des pièces
        roomContents.put("LIVING_ROOM", new ArrayList<>());
        roomContents.put("KITCHEN", new ArrayList<>());
        roomContents.put("BEDROOM", new ArrayList<>());
        roomContents.put("BATHROOM", new ArrayList<>());

        // Ajout d'objets dans les pièces
        roomContents.get("LIVING_ROOM").add("SOFA");
        roomContents.get("LIVING_ROOM").add("TV");
        roomContents.get("KITCHEN").add("FRIDGE");
        roomContents.get("KITCHEN").add("TABLE");
        roomContents.get("BEDROOM").add("BED");
        roomContents.get("BATHROOM").add("SINK");

        // Initialisation des obstacles
        obstacles.add("CHAIR");
        obstacles.add("TABLE");

        // Initialisation des emplacements d'objets
        objectLocations.put("CUP", "KITCHEN");
        objectLocations.put("BOOK", "LIVING_ROOM");
        objectLocations.put("REMOTE", "LIVING_ROOM");

        // Initialisation des statuts d'appareils
        deviceStatus.put("LIGHTS_LIVING_ROOM", false);
        deviceStatus.put("LIGHTS_KITCHEN", false);
        deviceStatus.put("TV", false);
        deviceStatus.put("FRIDGE", true);
    }

    private void registerServices() {
        DFAgentDescription dfd = new DFAgentDescription();
        dfd.setName(getAID());

        ServiceDescription sd = new ServiceDescription();
        sd.setType("environment");
        sd.setName("GAIA-RoboCupHome-Environment");
        dfd.addServices(sd);

        try {
            DFService.register(this, dfd);
        } catch (FIPAException fe) {
            fe.printStackTrace();
        }
    }

    // Implémentation des méthodes de l'interface EnvironmentRole

    @Override
    public void manageObjects() {
        // Gestion des objets dans l'environnement
        System.out.println("Managing environment objects...");
    }

    @Override
    public void trackObstacles() {
        // Suivi des obstacles
        System.out.println("Tracking obstacles: " + obstacles);
    }

    @Override
    public void controlDevices() {
        // Contrôle des appareils
        System.out.println("Controlling devices...");
    }

    @Override
    public boolean canModifyRoom(String room) {
        // Vérification des permissions selon GAIA
        return roomContents.containsKey(room);
    }

    @Override
    public boolean canControlDevice(String device) {
        // Vérification des permissions selon GAIA
        return deviceStatus.containsKey(device);
    }

    @Override
    public void updateEnvironmentState() {
        // Mise à jour de l'état de l'environnement
        System.out.println("Updating environment state...");
    }

    @Override
    public void simulateChanges() {
        // Simulation de changements aléatoires dans l'environnement
        double random = Math.random();

        if (random < 0.2) {
            // Basculer un appareil aléatoire
            String[] devices = deviceStatus.keySet().toArray(new String[0]);
            if (devices.length > 0) {
                int index = (int) (Math.random() * devices.length);
                String device = devices[index];
                deviceStatus.put(device, !deviceStatus.get(device));
                System.out.println("Environment automatically toggled device: " + device + " to " + deviceStatus.get(device));
            }
        } else if (random < 0.4) {
            // Déplacer un objet aléatoire
            String[] objects = objectLocations.keySet().toArray(new String[0]);
            String[] rooms = roomContents.keySet().toArray(new String[0]);

            if (objects.length > 0 && rooms.length > 0) {
                int objectIndex = (int) (Math.random() * objects.length);
                int roomIndex = (int) (Math.random() * rooms.length);

                String object = objects[objectIndex];
                String room = rooms[roomIndex];

                objectLocations.put(object, room);
                System.out.println("Environment automatically moved object: " + object + " to " + room);
            }
        }
    }

    // Comportements JADE correspondant aux activités GAIA

    private class EnvironmentUpdateBehaviour extends CyclicBehaviour {
        @Override
        public void action() {
            // Utilisation du protocole d'interaction GAIA pour les mises à jour d'environnement
            MessageTemplate mt = MessageTemplate.MatchPerformative(ACLMessage.REQUEST);
            ACLMessage msg = myAgent.receive(mt);

            if (msg != null) {
                String content = msg.getContent();

                // Traitement selon le protocole GAIA
                if (content.startsWith("UPDATE_ENVIRONMENT:")) {
                    String action = content.substring("UPDATE_ENVIRONMENT:".length());
                    processEnvironmentAction(action);

                    // Réponse selon le protocole GAIA
                    ACLMessage reply = msg.createReply();
                    reply.setPerformative(ACLMessage.INFORM);
                    reply.setContent(InteractionProtocols.EnvironmentUpdate.UPDATE_SUCCESS + ":true");
                    myAgent.send(reply);
                }
            } else {
                block();
            }
        }

        private void processEnvironmentAction(String action) {
            if (action.startsWith("ADD_OBSTACLE:")) {
                String obstacle = action.substring("ADD_OBSTACLE:".length());
                obstacles.add(obstacle);
                System.out.println("Added obstacle: " + obstacle);
            } else if (action.startsWith("REMOVE_OBSTACLE:")) {
                String obstacle = action.substring("REMOVE_OBSTACLE:".length());
                obstacles.remove(obstacle);
                System.out.println("Removed obstacle: " + obstacle);
            } else if (action.startsWith("MOVE_OBJECT:")) {
                String[] parts = action.substring("MOVE_OBJECT:".length()).split(":");
                if (parts.length == 2) {
                    String object = parts[0];
                    String location = parts[1];
                    objectLocations.put(object, location);
                    System.out.println("Moved object " + object + " to " + location);
                }
            } else if (action.startsWith("TOGGLE_DEVICE:")) {
                String device = action.substring("TOGGLE_DEVICE:".length());
                if (deviceStatus.containsKey(device)) {
                    deviceStatus.put(device, !deviceStatus.get(device));
                    System.out.println("Toggled device " + device + " to " + deviceStatus.get(device));
                }
            }
        }
    }

    private class EnvironmentSimulationBehaviour extends TickerBehaviour {
        public EnvironmentSimulationBehaviour(Agent a, long period) {
            super(a, period);
        }

        @Override
        protected void onTick() {
            simulateChanges();
            updateEnvironmentState();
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

            // Construction du statut de l'environnement
            StringBuilder status = new StringBuilder();

            // Ajout des obstacles
            status.append("OBSTACLES:");
            for (String obstacle : obstacles) {
                status.append(obstacle).append(",");
            }
            status.append(";");

            // Ajout des emplacements d'objets
            status.append("OBJECTS:");
            for (Map.Entry<String, String> entry : objectLocations.entrySet()) {
                status.append(entry.getKey()).append("=").append(entry.getValue()).append(",");
            }
            status.append(";");

            // Ajout des statuts d'appareils
            status.append("DEVICES:");
            for (Map.Entry<String, Boolean> entry : deviceStatus.entrySet()) {
                status.append(entry.getKey()).append("=").append(entry.getValue()).append(",");
            }

            msg.setContent(status.toString());
            myAgent.send(msg);
        }
    }
}
