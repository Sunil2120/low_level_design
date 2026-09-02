
import java.util.concurrent.atomic.AtomicInteger;



class PurchaseCounter{
    private int count = 0;

    public void increment() {

        synchronized (this) {
            count++;
        }
        
    }

    public int getCount(){
        return count;
    }
}

class PurchaseAtomicCounter{

    private final AtomicInteger likes = new AtomicInteger(0);

    public void incrementLikes(){//atomic operation

        int prev, next;
        do { 
            prev = likes.get();
            next = prev+1;
        } while (!likes.compareAndSet(prev, next));
    }

    public int getCount(){
        return likes.get();
    }
}


class RaceConditionDemo{
    public static void main(String[] args) throws InterruptedException{
        
        PurchaseCounter counter = new PurchaseCounter();

        Runnable runnable = () -> {
            for(int i=0;i<100;i++){
                counter.increment();
            }
        };

        Thread t1 = new Thread(runnable);
        Thread t2 = new Thread(runnable);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Total Purchases : " + counter.getCount());
    }
}

class Main {
    public static void main(String[] args) throws InterruptedException{
        
        PurchaseCounter counter = new PurchaseCounter();

        Runnable runnable = () -> {
            for(int i=0;i<1000;i++){
                counter.increment();
            }
        };

        Thread t1 = new Thread(runnable);
        Thread t2 = new Thread(runnable);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Total Purchases : " + counter.getCount());
    }
}