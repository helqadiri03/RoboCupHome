package robocuphome.gaia.roles;

/**
 * Interface définissant le rôle Robot selon la méthodologie GAIA
 */
public interface ControllerRole {
    // Responsabilités
    void coordinateAgents();
    void assignTasks();
    void monitorSystem();

    // Permissions
    boolean canCommandAgent(String agentId);
    boolean canAccessAllData();

    // Activités
    void processStatusUpdates();
    void makeDecisions();
}