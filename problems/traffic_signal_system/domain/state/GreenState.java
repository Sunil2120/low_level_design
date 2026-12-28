package problems.traffic_signal_system.domain.state;

import problems.traffic_signal_system.domain.TrafficLight;

public class GreenState implements TrafficLightState {

    @Override
    public void turnGreen(TrafficLight trafficLight) {
        System.out.println("Already in Green");
    }

    @Override
    public void turnRed(TrafficLight trafficLight) {
        System.out.println("Can't trun Red from Green");
    }

    @Override
    public void turnYellow(TrafficLight trafficLight) {
        trafficLight.setCurrentState(new YellowState());
        System.out.println("GREEN -> YELLOW");
    }

    @Override
    public void turnOff(TrafficLight trafficLight) {
        trafficLight.setCurrentState(new OffState());
        System.out.println("TURN OFF Traffic Light");
    }

    @Override
    public String getStateName() {
        return "GREEN";
    }

    @Override
    public boolean canTransitionTo(TrafficLightState newState) {
        return (newState.getStateName() == "YELLOW");
    }
}
