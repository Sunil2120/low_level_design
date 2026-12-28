package problems.traffic_signal_system.domain.state;

import problems.traffic_signal_system.domain.TrafficLight;

public interface TrafficLightState {
    void turnGreen(TrafficLight trafficLight);

    void turnRed(TrafficLight trafficLight);

    void turnYellow(TrafficLight trafficLight);

    void turnOff(TrafficLight trafficLight);

    String getStateName();

    boolean canTransitionTo(TrafficLightState newState);
}
