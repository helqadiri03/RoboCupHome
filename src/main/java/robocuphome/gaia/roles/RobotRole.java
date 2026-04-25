package robocuphome.gaia.roles;

public interface RobotRole {
    // Responsabilités (liveness properties)
    void moveToLocation(String location);
    void performTask(String task);
    void manageBattery();

    // Permissions (safety properties)
    boolean canAccessLocation(String location);
    boolean hasEnoughBattery(int requiredLevel);

    // Activités
    void updateStatus();
    void reportPosition();
}