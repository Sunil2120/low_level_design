package problems.traffic_signal_system.domain;

public class SignalTiming {
    private String intersectionId;
    private int greenDuration;
    private final int yellowDuration = 3;// seconds
    private boolean isDynamic;

    public SignalTiming(String id) {
        this.intersectionId = id;
        this.greenDuration = 10;// default
        this.isDynamic = false;
    }

    public int getGreenDuration() {
        return this.greenDuration;
    }

    public void setGreenDuration(int duration) {
        this.greenDuration = duration;
    }

}
