import java.util.concurrent.CountDownLatch;
// A synchronization aid that allows one or more threads to wait until a set of operations being performed in other threads completes.
public class CountDownLatchCode {
    public static void main(String[] args) throws InterruptedException {
        // initialize countdown latch with no of worker threads
        CountDownLatch countDownLatch = new CountDownLatch(3);
        Worker worker1 = new Worker(1000,countDownLatch, "thread1");
        Worker worker2 = new Worker(2000,countDownLatch, "thread2");
        Worker worker3 = new Worker(3000,countDownLatch, "thread3");
        worker1.start();
        worker2.start();
        worker3.start();
        // make other thread wait until worker threads complete
        countDownLatch.await();
        System.out.println(Thread.currentThread().getName() + " has finished");
    }
}

class Worker extends Thread {
    private int delay;
    private CountDownLatch latch;
    public Worker(int delay, CountDownLatch latch, String name) {
        super(name);
        this.delay = delay;
        this.latch = latch;
    }
    public void run() {
        try {
            Thread.sleep(delay);
            // decreases count values of latch
            latch.countDown();
            System.out.println(Thread.currentThread().getName() + " finished");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}