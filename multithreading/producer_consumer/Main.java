import java.util.concurrent.*;


class CoffeeMachine{
    private boolean isCoffeeReady = false;

    public synchronized void makeCoffee() throws InterruptedException {

        while(isCoffeeReady){
            //coffee is ready wait till the consumer consumes it
            //buffer is full, don't produce 
            wait();//release the current holding lock
        }

        System.out.println("Preparing Coffee..");
        Thread.sleep(1000);
        isCoffeeReady = true;
        notify();//notify consumer thread that coffee is ready
    }

    public synchronized void drinkCoffee() throws InterruptedException {

        while(!isCoffeeReady){
            //coffee is not ready wait
            //Buffer is empty, don't consumer
            wait();//rlease the current holding lock
        }
        
        System.out.println("Drinking Coffee..");
        Thread.sleep(1000);

        isCoffeeReady = false;
        notify();//notify producer thread to produce coffee
    }

    
}

class Main{
    public static void main(String[] args){

        CoffeeMachine coffeeMachine = new CoffeeMachine();
        Thread producer = new Thread(() -> {
            while(true) {
                try{
                    coffeeMachine.makeCoffee();
                }
                catch(InterruptedException ex){};
                
            }
        });

        Thread consumer = new Thread(() -> {
            while(true){
                try{
                    coffeeMachine.drinkCoffee();
                }
                catch(InterruptedException ex){};
            }
        });

        producer.start();
        consumer.start();
    }
}