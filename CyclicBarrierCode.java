import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

// A CyclicBarrier is a synchronizer that allows a set of threads to wait for each other to reach a common execution point, also called a barrier.
// The barrier is called cyclic because it can be re-used after the waiting threads are released.
public class CyclicBarrierCode {
    public static void main(String[] args) {
        // Creating a barrier count 'i.e' thread count and message after all thread reach barrier
        CyclicBarrier barrier = new CyclicBarrier(3, () -> System.out.println("Worker thread execution completed, processing together!!"));

        TaskBarrier t1 = new TaskBarrier(100, barrier);
        TaskBarrier t2 = new TaskBarrier(200, barrier);
        TaskBarrier t3 = new TaskBarrier(300, barrier);
        t1.start();
        t2.start();
        t3.start();
    }
}

class TaskBarrier extends Thread {
    int delay;
    CyclicBarrier barrier;

    public TaskBarrier(int delay, CyclicBarrier barrier) {
        this.delay = delay;
        this.barrier = barrier;
    }

    @Override
    public void run() {
        try {
            System.out.println(Thread.currentThread().getName() + " thread under execution");
            Thread.sleep(delay);
            System.out.println(Thread.currentThread().getName() + " thread reached barrier");
            barrier.await();
        } catch (InterruptedException | BrokenBarrierException e) {
            throw new RuntimeException(e);
        }
    }
}
