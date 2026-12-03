import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

// Atomic Variables provide lock-free, thread-safe operations on single variables.
// They ensure atomicity and visibility using low-level Compare-And-Swap (CAS) operations without using synchronization.
public class AtomicVariableCode {
    public static void main(String[] args) {

        // AtomicInteger
        AtomicInteger atomicInteger = new AtomicInteger(5);

        atomicInteger.incrementAndGet(); // 6
        atomicInteger.addAndGet(3); // 9
        atomicInteger.getAndDecrement(); // 9
        atomicInteger.decrementAndGet(); // 7

        atomicInteger.getAndAdd(5); // 7
        atomicInteger.addAndGet(5); // 17

        atomicInteger.getAndUpdate(x -> x * 2); // 17
        atomicInteger.updateAndGet(x -> x * 2); // 68

        System.out.println("Final value of integer: " + atomicInteger.get());

        // AtomicLong
        AtomicLong atomicLong = new AtomicLong(100);

        atomicLong.getAndAdd(50);   // 100
        atomicLong.getAndDecrement();    // 150
        atomicLong.decrementAndGet();    // 148

        atomicLong.getAndAdd(50L); // 148
        atomicLong.addAndGet(50L); // 248

        atomicLong.getAndUpdate(x -> x * 2); // 248
        atomicLong.updateAndGet(x -> x * 2); // 992
        System.out.println("Final value of long: " + atomicLong.get());

        // AtomicBoolean

        AtomicBoolean atomicBoolean = new AtomicBoolean(true);

        atomicBoolean.get(); // true
        atomicBoolean.set(false); // void
        atomicBoolean.lazySet(true); // void
        atomicBoolean.get(); // true
        atomicBoolean.getAndSet(false); // true
        System.out.println("Final value of boolean: " + atomicBoolean.get());

    }
}
