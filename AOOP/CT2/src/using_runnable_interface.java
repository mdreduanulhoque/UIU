class threadB implements Runnable{
    String name;
    threadB(String name){
        this.name = name;
    }

    @Override
    public void run() {
        for(int i = 0; i < 10; i++){
            System.out.println("From " + this.name + " : "  +  i);
        }
        System.out.println(this.name + " execution ended");
    }
}


public class using_runnable_interface {
    public static void main(String[] args) {
        Thread t1 = new Thread(new threadB("thread 1"));
        Thread t2 = new Thread(new threadB("thread 2"));

        t1.start();
        t2.start();
    }
}
