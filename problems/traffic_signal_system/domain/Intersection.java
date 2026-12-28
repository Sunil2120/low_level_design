package problems.traffic_signal_system.domain;

import java.util.HashMap;
import java.util.Map;

public class Intersection {

    private final String id;
    private final String name;
    private Map<Direction, TrafficLight> trafficLights;
    private boolean isEmergencyMode;
    private Direction emergencyDirection;
    private boolean isCyclePaused;

    public Intersection(String id, String name) {
        this.id = id;
        this.name = name;
        this.trafficLights = new HashMap<>();
        this.isEmergencyMode = false;
        this.isCyclePaused = false;
        this.emergencyDirection = null;
        for (Direction direction : Direction.values()) {
            trafficLights.put(direction, new TrafficLight(direction));
        }
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return this.name;
    }

    public Map<Direction, TrafficLight> getTrafficLights() {
        return this.trafficLights;
    }

    public boolean isEmergencyMode() {
        return this.isEmergencyMode;
    }

    public Direction getEmergencyDirection() {
        return this.emergencyDirection;
    }

    public boolean isCyclePaused() {
        return this.isCyclePaused;
    }

    public void setEmergencyMode(boolean mode) {
        this.isEmergencyMode = mode;
    }

    public void setEmergencyDirection(Direction direction) {
        this.emergencyDirection = direction;
    }

    public void setPauseCycle(boolean value) {
        this.isCyclePaused = value;
    }

}
