import java.util.concurrent.*;


class SMSThread extends Thread{

    @Override
    public void run(){
         try {
           Thread.sleep(3000); 
           System.out.println("SMS Sent");
        } catch (InterruptedException e) {

        }
    } 
}


class EmailThread extends Thread{

    @Override
    public void run(){
         try {
           Thread.sleep(2000); 
           System.out.println("Email Sent");
        } catch (InterruptedException e) {

        }
    } 
}

class ETACalculatorThread extends Thread{

    @Override
    public void run(){
         try {
           Thread.sleep(2000); 
            System.out.println("ETA Calculator : 25 mins");
        } catch (InterruptedException e) {

        }
    } 
}


class SMSTask implements Runnable{

    @Override
    public void run(){
        try {
           Thread.sleep(3000); 
           System.out.println("SMS Sent");
        } catch (InterruptedException e) {

        }
    } 
}

class EmailTask implements Runnable{

    @Override
    public void run(){
         try {
           Thread.sleep(2000); 
           System.out.println("Email Sent");
        } catch (InterruptedException e) {

        }
    } 
}

/*class ETACalculatorTask implements Runnable{

    @Override
    public void run(){
         try {
           Thread.sleep(2000); 
            System.out.println("ETA Calculator : 25 mins");
        } catch (InterruptedException e) {

        }
    } 
}*/

class ETACalculatorTask implements Callable<String>{

    @Override
    public String call() throws InterruptedException{
        Thread.sleep(2000); 
        return "25 Minutes";
    }
}



class OrderService{

    public void order(){
        /*sendSMS();
        System.out.println("Task 1 done");
        sendEmailNotification();
        System.out.println("Task 2 done");
        System.out.println("ETA Calculator : " + etaCalcuator());
        System.out.println("Task 3 done");
        System.out.println("Order Placed");*/

        /*Thread smsThread = new SMSThread();
        Thread emailThread = new EmailThread();
        Thread etaThread = new ETACalculatorThread();*/

        /*Thread smsThread = new Thread(new SMSTask());
        Thread emailThread = new Thread(new EmailTask());
        //Thread etaThread = new Thread(new ETACalculatorTask());
        FutureTask<String> etaTask = new FutureTask<>(new ETACalculatorTask());
        Thread etaThread = new Thread(etaTask);

        smsThread.start();
        System.out.println("Task 1 done");
        emailThread.start();//start() internally calls run() method
        System.out.println("Task 2 done");
        etaThread.start();
        System.out.println("Task 3 done");

        try {
            smsThread.join();//wait until thread is destroyed(when thread completes its execution)
            emailThread.join();
            System.out.println("ETA estimated : "+ etaTask.get());//waits until we get the result
            System.out.println("Order Placed");
        } catch (Exception e) {
        }*/

       //using ExecutorService
       ExecutorService executorService = Executors.newFixedThreadPool(3);

        //SMSTask smsTask = new SMSTask();//Runnable
        Runnable smsTask = new Runnable(){
            @Override
            public void run(){
                try {
                Thread.sleep(3000); 
                System.out.println("SMS Sent");
                } catch (InterruptedException e) {

                }
            }
        };

        //EmailTask emailTask = new EmailTask();//Runnable
        Runnable emailTask = () -> {
            try {
                Thread.sleep(2000); 
                System.out.println("Email Sent");
            } catch (InterruptedException e) {

            }
        };
        ETACalculatorTask etaTask = new ETACalculatorTask();//Callable

        executorService.submit(smsTask);//submit method is used to submit both Runnable and Callable tasks
        System.out.println("Task 1 done");
        executorService.submit(emailTask);
        System.out.println("Task 2 done");
        Future<String> etaResult = executorService.submit(etaTask);
        System.out.println("Task 3 done");

        try {
           System.out.println("ETA estimated : "+ etaResult.get());//waits until we get the result 
        } catch (InterruptedException | ExecutionException e) {
        }
        
        executorService.shutdown();
    }

    private void sendSMS(){
        try {
           Thread.sleep(3000); 
        } catch (InterruptedException e) {

        }
    }

    private void sendEmailNotification(){
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
        }
    }

    private String etaCalcuator(){
        try {
            Thread.sleep(4000);
        } catch (InterruptedException e) {
        }
        return "30 minutes";
    }

}

class Main{
    public static void main(String[] args) {
        OrderService orderService = new OrderService();
        orderService.order();
    }
}