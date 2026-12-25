class sum_thread extends Thread{
    int[] arr;
    int start;
    int end;
    int part_sum = 0;

    public sum_thread(int[] arr, int start, int end) {
        this.arr = arr;
        this.start = start;
        this.end = end;
    }

    @Override
    public void run() {
        for (int i = start; i <= end; i++){
            int is = part_sum;
            part_sum += arr[i];
            System.out.println("From " + this.getName() + " : " + is + " + " + arr[i] + " = " + part_sum);
        }
        System.out.println("Partial sum of " + this.getName() + " is " + part_sum);
    }

    public int getPart_sum() {
        return part_sum;
    }
}

public class sum_of_n_using_multithreading {
    public static void main(String[] args) throws InterruptedException {
        int[] arr = {0,1,2,3,4,5,6,7,8,9,10};
        sum_thread s1 = new sum_thread(arr, 0, 3);
        sum_thread s2 = new sum_thread(arr, 4, 6);
        sum_thread s3 = new sum_thread(arr, 7, 10);

        s1.start();
        s2.start();
        s3.start();

        s1.join();
        s2.join();
        s3.join();

        int total_sum = s1.getPart_sum() + s2.getPart_sum() + s3.getPart_sum();

        System.out.println("Total sum = " + total_sum);

    }
}
