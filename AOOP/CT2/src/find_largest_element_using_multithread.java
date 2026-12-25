class find_largest extends Thread{
    int[] arr;
    int start;
    int end;
    int largest = Integer.MIN_VALUE;

    public find_largest(int[] arr, int start, int end) {
        this.arr = arr;
        this.start = start;
        this.end = end;
    }

    @Override
    public void run() {
        for (int i = start; i <= end; i++){
            if(arr[i] > largest){
                largest = arr[i];
            }
        }
        System.out.println("Largest number in " + this.getName() + " is " + largest);
    }

    public int getLargest() {
        return largest;
    }
}

public class find_largest_element_using_multithread {
    public static void main(String[] args) throws InterruptedException {
        int[] arr = {482, 917, 135, 764, 293, 608, 851, 47, 526, 379, 999};
        find_largest fl1 = new find_largest(arr, 0, 3);
        find_largest fl2 = new find_largest(arr, 4, 6);
        find_largest fl3 = new find_largest(arr, 7, 10);

        fl1.start();
        fl2.start();
        fl3.start();

        fl1.join();
        fl2.join();
        fl3.join();

        int theLargest = 0;
        if(fl1.getLargest() > fl2.getLargest() && fl1.getLargest() > fl3.getLargest()){
            theLargest = fl1.getLargest();
        }else if(fl2.getLargest() > fl1.getLargest() && fl2.getLargest() > fl3.getLargest()){
            theLargest = fl2.getLargest();
        }else{
            theLargest = fl3.getLargest();
        }

        System.out.println("The largest = " + theLargest);
    }
}
