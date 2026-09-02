import java.util.concurrent.*;

class RideMatchingService{

    public void requestRide(String riderId){

        Thread thread = new Thread(()-> {
            System.out.println("Matching rider "+ riderId + " to a driver");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
            }
            System.out.println("Ride matched for rider "+ riderId);
        });

        thread.start();

    }
}

class FutureExample{

    private static final ExecutorService executor = Executors.newFixedThreadPool(2);
    public static void main(String[] args) {
        
        Future<Integer> future = executor.submit(() -> {
            Thread.sleep(1000);
            return 10;
        });

        System.out.println("Doiing some other work");
        try{
            Integer result = future.get();
            System.out.println("result obtained : "+result);
        }
        catch(Exception e){

        }

        executor.shutdown();
        
    }
}

class EmailService {
    private static final ExecutorService executor = Executors.newFixedThreadPool(10);

    public static void sendEmail(String emailId){
        executor.submit(() -> {
            System.out.println("Sending email to : "+ emailId + " on "+ Thread.currentThread().getName());

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            System.out.println("Email sent to :"+emailId);
        });
    }

    public static void main(String[] args){

        for(int i=0;i<25;i++){
            EmailService.sendEmail("user "+ i + "@gmail.com");
        }

        EmailService.executor.shutdown();
    }

}

class Main{
    public static void main(String[] args){

        /*RideMatchingService rideMatchingService = new RideMatchingService();

        rideMatchingService.requestRide("rider-1");
        System.out.println("task1 running...");

        rideMatchingService.requestRide("rider-2");
        System.out.println("task2 running...");*/

        ScheduledExecutorService scheduledExecutorService = Executors.newScheduledThreadPool(1);
        Runnable runnable = () -> {
            System.out.println("Cleaning up sessions");
        };

        scheduledExecutorService.scheduleAtFixedRate(runnable, 0, 5, TimeUnit.SECONDS);

    }
}