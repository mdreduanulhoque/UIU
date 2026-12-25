class find_smallest extends Thread{
    int[] arr;
    int start;
    int end;
    int smallest = Integer.MAX_VALUE;

    public find_smallest(int[] arr, int start, int end) {
        this.arr = arr;
        this.start = start;
        this.end = end;
    }

    @Override
    public void run() {
        for (int i = start; i <= end; i++){
            if(arr[i] < smallest){
                smallest = arr[i];
            }
        }
        System.out.println("smallest number in " + this.getName() + " is " + smallest);
    }

    public int getsmallest() {
        return smallest;
    }
}

public class find_smallest_element_using_multithread {
    public static void main(String[] args) throws InterruptedException {
        int[] arr = {482, 917, 135, 764, 293, 608, 851, 47, 526, 379, 999};
        find_smallest fl1 = new find_smallest(arr, 0, 3);
        find_smallest fl2 = new find_smallest(arr, 4, 6);
        find_smallest fl3 = new find_smallest(arr, 7, 10);

        fl1.start();
        fl2.start();
        fl3.start();

        fl1.join();
        fl2.join();
        fl3.join();

        int thesmallest = 0;
        if(fl1.getsmallest() < fl2.getsmallest() && fl1.getsmallest() < fl3.getsmallest()){
            thesmallest = fl1.getsmallest();
        }else if(fl2.getsmallest() < fl1.getsmallest() && fl2.getsmallest() < fl3.getsmallest()){
            thesmallest = fl2.getsmallest();
        }else{
            thesmallest = fl3.getsmallest();
        }

        System.out.println("The smallest = " + thesmallest);
    }
}
