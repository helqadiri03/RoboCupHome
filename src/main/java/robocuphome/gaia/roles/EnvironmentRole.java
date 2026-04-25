package robocuphome.gaia.roles;

public interface EnvironmentRole {
    // Responsabilités
    void manageObjects();
    void trackObstacles();
    void controlDevices();

    // Permissions
    boolean canModifyRoom(String room);
    boolean canControlDevice(String device);

    // Activités
    void updateEnvironmentState();
    void simulateChanges();
}
