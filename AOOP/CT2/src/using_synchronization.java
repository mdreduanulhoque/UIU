class Customer extends Thread{
    int balance;

    Customer(int balance){
        this.balance = balance;
    }

    // Main intention: Only single Thread will be able to access the method at a time
    synchronized void withdraw(int amount){
        if(balance-amount >= 0){
            this.balance -= amount;
            System.out.println(Thread.currentThread().getName() + ": Withdraw " + amount + " has been successful !!\nNew balance " + this.balance);
        }else{
            System.out.println("Not enough balance");
        }
    }
}

public class using_synchronization {
    public static void main(String[] args) {
        Customer c1 = new Customer(5000);

        Thread t1 = new Thread(()->{
            c1.withdraw(2000);
        }, "Thread 1");
        Thread t2 = new Thread(()->{
            c1.withdraw(2000);
        }, "Thread 2");
        Thread t3 = new Thread(()->{
            c1.withdraw(2000);
        }, "Thread 3");

        t1.start();
        t2.start();
        t3.start();
    }
}
