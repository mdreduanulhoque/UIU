class threadA extends Thread{
    String name;
    threadA(String name){
        this.name = name;
    }

    @Override
    public void run() {
        for (int i = 0; i < 10; i++){
            System.out.println("From " + this.name + " : " + i);
        }
        System.out.println("Execution end for " + this.name);
    }
}


public class using_thread_class {
    public static void main(String[] args) {
        threadA t1 = new threadA("t1");
        threadA t2 = new threadA("t2");

        t1.start();
        t2.start();
    }
}
