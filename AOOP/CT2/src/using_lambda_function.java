public class using_lambda_function {
    public static void main(String[] args) {
        Thread t1 = new Thread(()-> {
            for (int i = 0; i < 10; i++) {
                System.out.println("from " + Thread.currentThread().getName() + " : " + i);
            }
            System.out.println("Execution ends for " +  Thread.currentThread().getName());
        }, "Thread 1");

        Thread t2 = new Thread(()->{
            for (int i = 0; i < 10; i++) {
                System.out.println("from " + Thread.currentThread().getName() + " : " + i);
            }
            System.out.println("Execution ends for " +  Thread.currentThread().getName());
        }, "Thread 2");

        t1.start();
        t2.start();
    }


}
