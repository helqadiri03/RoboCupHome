package robocuphome.gaia.architecture;

/**
 * Définition de la structure organisationnelle selon GAIA
 */
public class OrganizationalStructure {

    /**
     * Type d'organisation: Hiérarchique centralisée
     * Le ControllerAgent est au sommet de la hiérarchie et coordonne
     * les RobotAgent et EnvironmentAgent qui sont au même niveau.
     */
    public static final String ORGANIZATION_TYPE = "HIERARCHICAL_CENTRALIZED";

    /**
     * Règles organisationnelles
     */
    public static class OrganizationalRules {
        // Règle de communication: toute communication entre agents doit passer par le contrôleur
        public static final String COMMUNICATION_RULE = "ALL_COMMUNICATION_VIA_CONTROLLER";

        // Règle de coordination: le contrôleur est responsable de l'assignation des tâches
        public static final String COORDINATION_RULE = "CONTROLLER_ASSIGNS_TASKS";

        // Règle d'autorité: le contrôleur a autorité sur tous les autres agents
        public static final String AUTHORITY_RULE = "CONTROLLER_HAS_AUTHORITY";
    }

    /**
     * Topologie du système
     */
    public static class SystemTopology {
        // Le contrôleur est connecté à tous les agents
        public static final String CONTROLLER_CONNECTIONS = "ALL";

        // Les agents robots ne sont pas directement connectés entre eux
        public static final String ROBOT_CONNECTIONS = "NONE";

        // L'agent environnement n'est connecté qu'au contrôleur
        public static final String ENVIRONMENT_CONNECTIONS = "CONTROLLER_ONLY";
    }
}
