class Counter {
    private int count = 0;
    public int getCount() {
        return count;
    }
    // synchronized methods
    public synchronized void incCount() {
        System.out.println(Thread.currentThread().getName()+" thread increments count");
        count++;
    }
}

public class MethodSynchronization {
    public static void main(String[] args) throws InterruptedException {
        Counter counter = new Counter();
        System.out.println("Initial value of count: "+counter.getCount());
        Thread thread1 = new Thread(
                counter::incCount
        );
        // Make sure thread1 runs first
        thread1.start();
        thread1.join();

        Thread thread2 = new Thread(
                counter::incCount
        );
        // Make sure thread2 runs after thread1 and updates same count
        thread2.start();
        thread2.join();
        System.out.println("Final value of count: "+counter.getCount());
    }
}
