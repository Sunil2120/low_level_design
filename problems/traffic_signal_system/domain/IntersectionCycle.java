package problems.traffic_signal_system.domain;

public class IntersectionCycle {
    private int intersectionId;
    private Direction currentPhase; // 0=NORTH, 1=EAST, 2=SOUTH, 3=WEST
    private boolean isPaused;
    private Direction pausedAtPhase;
    private long phaseStartTime;
    private long pauseStartTime; // NEW: Track when pause started
    private long totalPauseTime; // NEW: Track total pause duration

    public IntersectionCycle(int intersectionId) {
        this.intersectionId = intersectionId;
        this.currentPhase = Direction.NORTH;
        this.isPaused = false;
        this.pausedAtPhase = null;
        this.phaseStartTime = System.currentTimeMillis();
        this.pauseStartTime = 0;
        this.totalPauseTime = 0;
        System.out.println("Intersection cycle created for intersection: " + intersectionId);
    }

    public int getIntersectionId() {
        return intersectionId;
    }

    public void setCurrentPhase(Direction direction) {
        this.currentPhase = direction;
    }

    public void setIsPaused(boolean value) {
        this.isPaused = value;
    }

    public Direction getCurrentPhase() {
        return currentPhase;
    }

    public boolean isPaused() {
        return isPaused;
    }

    public Direction getPausedAtPhase() {
        return pausedAtPhase;
    }

    public long getPhaseStartTime() {
        return phaseStartTime;
    }

}
