import java.util.*;


//Strategy Interface
interface MatchingStrategy{
    void match(String riderLocation);
}

class NearestStrategy implements MatchingStrategy{

    @Override
    public void match(String riderLocation){
        System.out.println("Matching with the nearest available driver to " + riderLocation);
    }
}

class SurgePriorityStrategy implements MatchingStrategy{

    @Override
    public void match(String riderLocation){
        System.out.println("Matching rider using surge pricing priority near " + riderLocation);
    }
}

class AirportQueueStrategy implements MatchingStrategy{

    @Override
    public void match(String riderLocation){
        System.out.println("Matching using FIFO airport queue for " + riderLocation);
    }
}

//Service

class RideMatchingService{
    private MatchingStrategy strategy;

    public RideMatchingService(MatchingStrategy strategy){
        this.strategy = strategy;
    }

    public void setStrategy(MatchingStrategy strategy){
        this.strategy = strategy;
    }

    public void matchRider(String riderLocation){
        this.strategy.match(riderLocation);
    }
}


/*class RideMatchingService{//Violates SRP and OCP
    public void matchRider(String riderLocation, String matchingType){
        if (matchingType.equals("NEAREST")) {
            // Find nearest driver
            System.out.println("Matching rider at " + riderLocation + " with nearest driver.");
        } else if (matchingType.equals("SURGE_PRIORITY")) {
            // Match based on surge area logic
            System.out.println("Matching rider at " + riderLocation + " based on surge pricing priority.");
        } else if (matchingType.equals("AIRPORT_QUEUE")) {
            // Use FIFO-based airport queue logic
            System.out.println("Matching rider at " + riderLocation + " from airport queue.");
        } else {
            System.out.println("Invalid matching strategy provided.");
        }
    }
}*/

class Main{
    public static void main(String[] args){
        RideMatchingService rideMatchingService = new RideMatchingService(new AirportQueueStrategy());
        rideMatchingService.matchRider("Terminal-1");


        RideMatchingService rideMatchingService2 = new RideMatchingService(new SurgePriorityStrategy());
        rideMatchingService2.matchRider("Bangalore");

        rideMatchingService2.setStrategy(new NearestStrategy());//changing behavior of an object at runtime
        rideMatchingService2.matchRider("KR Puram");
    }
}