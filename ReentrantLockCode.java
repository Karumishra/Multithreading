import java.util.concurrent.locks.ReentrantLock;
//  ReentrantLock provides a more flexible mechanism for thread synchronization compared to the synchronized keyword.
//  It allows threads to enter a lock multiple times (reentrant behavior) without causing deadlock on itself.
public class ReentrantLockCode {

    private final ReentrantLock reentrantLock = new ReentrantLock();

    public void callMeOnce() {
        try {
            System.out.println(Thread.currentThread().getName()+" acquired lock for method callMeOnce");
            reentrantLock.lock();
            callMeTwice();
        } finally {
            System.out.println(Thread.currentThread().getName()+" released lock for method callMeOnce");
            reentrantLock.unlock();
        }
    }

    public void callMeTwice() {
        try {
            System.out.println(Thread.currentThread().getName()+" acquired lock for method callMeTwice");
            reentrantLock.lock();
        } finally {
            System.out.println(Thread.currentThread().getName()+" released lock for method callTwice");
            reentrantLock.unlock();
        }
    }

    public static void main(String[] args) {
        ReentrantLockCode code = new ReentrantLockCode();
        System.out.println(Thread.currentThread().getName()+" thread under execution");
        // lock acquired by main thread 2 times and released
        code.callMeOnce();
    }
}
