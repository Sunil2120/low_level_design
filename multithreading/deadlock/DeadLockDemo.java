import java.util.*;
import java.util.concurrent.*;

class BankAccount{
    private final String name;
    private final int accountId;
    private int balance;

    public BankAccount(String name, int accountId, int balance){
        this.name = name;
        this.accountId = accountId;
        this.balance = balance;
    }

    public synchronized void deposit(int amount){
        balance += amount;
    }

    public synchronized void withdraw(int amount){
        balance -= amount;
    }
    public int getBalance() { return this.balance; }
    public int getAccountId() { return this.accountId; }
    public String getName() { return this.name; }
}


class TransferTask implements Runnable{
    private final BankAccount from;
    private final BankAccount to;
    private final int amount;

    public TransferTask(BankAccount from, BankAccount to, int amount){
        this.from = from;
        this.to = to;
        this.amount = amount;
    }

    @Override
    public void run(){
        BankAccount[] accounts = new BankAccount[] {from, to};
        Arrays.sort(accounts, (x, y) -> Integer.compare(x.getAccountId(), y.getAccountId()));
        synchronized(accounts[0]){
            System.out.println(Thread.currentThread().getName() + 
            " locked " + accounts[0].getName());

            try{
                Thread.sleep(300);
            }
            catch(InterruptedException ex) {}

            synchronized(accounts[1]){
                System.out.println(Thread.currentThread().getName() + 
                " locked " + accounts[1].getName());

                accounts[0].withdraw(amount);
                accounts[1].deposit(amount);

                System.out.println("Transferred " + amount + " from " + from.getName() + " to " + to.getName());

            }
        }
    }
}


class DeadLockDemo{
    public static void main(String[] args){
        BankAccount account1 = new BankAccount("A", 1, 1000);
        BankAccount account2 = new BankAccount("B", 2, 1500);

        Thread t1 = new Thread(new TransferTask(account1, account2, 500), "T1");
        Thread t2 = new Thread(new TransferTask(account2, account1, 300), "T2");

        t1.start();
        t2.start();

        try{
            t1.join();
            t2.join();
        }
        catch(InterruptedException ex){}


        System.out.println("Both threads finished execution.");
    }
}