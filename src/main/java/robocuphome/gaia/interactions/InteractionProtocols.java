package robocuphome.gaia.interactions;

/**
 * Définition des protocoles d'interaction selon GAIA
 */
public class InteractionProtocols {

    /**
     * Protocole d'assignation de tâche
     */
    public static class TaskAssignment {
        public static final String PROTOCOL_NAME = "TASK-ASSIGNMENT";
        public static final String INITIATOR = "ControllerRole";
        public static final String RESPONDER = "RobotRole";

        // Inputs from initiator
        public static final String TASK_TYPE = "taskType";
        public static final String TASK_LOCATION = "taskLocation";
        public static final String TASK_PRIORITY = "taskPriority";

        // Outputs to initiator
        public static final String ACCEPTANCE = "acceptance";
        public static final String ESTIMATED_COMPLETION_TIME = "estimatedCompletionTime";
    }

    /**
     * Protocole de mise à jour d'environnement
     */
    public static class EnvironmentUpdate {
        public static final String PROTOCOL_NAME = "ENVIRONMENT-UPDATE";
        public static final String INITIATOR = "ControllerRole";
        public static final String RESPONDER = "EnvironmentRole";

        // Inputs from initiator
        public static final String UPDATE_TYPE = "updateType";
        public static final String UPDATE_PARAMETERS = "updateParameters";

        // Outputs to initiator
        public static final String UPDATE_SUCCESS = "updateSuccess";
        public static final String CURRENT_STATE = "currentState";
    }

    /**
     * Protocole de rapport de statut
     */
    public static class StatusReport {
        public static final String PROTOCOL_NAME = "STATUS-REPORT";
        public static final String INITIATOR = "RobotRole";
        public static final String RESPONDER = "ControllerRole";

        // Inputs from initiator
        public static final String CURRENT_LOCATION = "currentLocation";
        public static final String CURRENT_TASK = "currentTask";
        public static final String BATTERY_LEVEL = "batteryLevel";

        // Outputs to initiator
        public static final String ACKNOWLEDGEMENT = "acknowledgement";
        public static final String NEW_INSTRUCTIONS = "newInstructions";
    }
}
