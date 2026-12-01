import java.util.concurrent.Semaphore;
// A semaphore controls access to a shared resource through the use of a counter. If the counter is greater than zero, then access is allowed.
// If it is zero, then access is denied. What the counter is counting are permits that allow access to the shared resource.
public class CountingSemaphoreCode {
    public static void main(String[] args) {
        // Indicates available resource count
        Semaphore semaphore = new Semaphore(3); // have count as 1 for binary semaphore
        SemaphoreWork w1 = new SemaphoreWork(100, semaphore);
        SemaphoreWork w2 = new SemaphoreWork(200, semaphore);
        SemaphoreWork w3 = new SemaphoreWork(300, semaphore);
        SemaphoreWork w4 = new SemaphoreWork(400, semaphore);

        w1.start();
        w2.start();
        w3.start();
        w4.start();
    }
}

class SemaphoreWork extends Thread {
    int delay;
    Semaphore semaphore;

    public SemaphoreWork(int delay, Semaphore semaphore) {
        this.delay = delay;
        this.semaphore = semaphore;
    }

    @Override
    public void run() {
        try {
            System.out.println(Thread.currentThread().getName() + " thread waiting for permit");
            semaphore.acquire();
            System.out.println(Thread.currentThread().getName() + " thread acquired permit, available permits " + semaphore.availablePermits());
            Thread.sleep(delay);
            System.out.println(Thread.currentThread().getName() + " thread completed execution");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            semaphore.release();
            System.out.println(Thread.currentThread().getName() + " thread released permit, available permits " + semaphore.availablePermits());
        }
    }
}