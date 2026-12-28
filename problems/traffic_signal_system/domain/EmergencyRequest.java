package problems.traffic_signal_system.domain;

public class EmergencyRequest {
    private String id;
    private Direction emergencyDirection;
    private int duration;
    private boolean isActive;
    private String intersectionId;

    public EmergencyRequest(String intersectionId, String id, Direction direction, int duration) {
        this.intersectionId = intersectionId;
        this.id = id;
        this.emergencyDirection = direction;
        this.duration = duration;
        this.isActive = true;
    }

    public Direction getEmergencyDirection() {
        return this.emergencyDirection;
    }

    public int getDuration() {
        return this.duration;
    }

    public boolean checkActive() {
        return this.isActive;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public void closeRequest() {
        this.isActive = false;
    }

    public void setDirection(Direction direction) {
        this.emergencyDirection = direction;
    }

}
