package problems.traffic_signal_system.domain;

import problems.traffic_signal_system.domain.state.RedState;
import problems.traffic_signal_system.domain.state.TrafficLightState;

public class TrafficLight {

    private final Direction direction;
    private TrafficLightState currentState;

    public TrafficLight(Direction direction) {
        this.direction = direction;
        this.currentState = new RedState();// start with red state
        System.out.println("Traffic Light created for direction:: " + direction);
    }

    public Direction getDirection() {
        return this.direction;
    }

    public void setCurrentState(TrafficLightState state) {
        this.currentState = state;
    }

    public TrafficLightState getCurrentState() {
        return this.currentState;
    }

}
