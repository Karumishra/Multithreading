import java.util.LinkedList;

/**
 * PRODUCER-CONSUMER PROBLEM
 * INTRODUCTION
 * The Producer-Consumer Problem is a classic synchronization problem in
 * multithreaded programming. It involves two types of threads:
 * 1. Producer - Generates data/items and places them into a shared buffer.
 * 2. Consumer - Retrieves and processes data/items from the shared buffer.
 * The shared buffer has limited capacity and cannot store an unlimited number
 * of items. Therefore, proper synchronization is required to ensure safe and
 * coordinated access to the buffer.
 * CORE IDEA
 * Both producer and consumer operate on the same bounded buffer.
 * Producer:
 * - Creates data such as tasks, messages, packets, or work units.
 * - Adds the generated data to the shared buffer.
 * Consumer:
 * - Removes data from the shared buffer.
 * - Processes the retrieved data.
 * RULES OF THE SYSTEM
 * 1. Buffer Full
 *    - When the buffer reaches its maximum capacity, the producer cannot add
 *      more items.
 *    - The producer must wait until the consumer removes an item.
 * 2. Buffer Empty
 *    - When there are no items in the buffer, the consumer cannot consume.
 *    - The consumer must wait until the producer adds an item.
 * 3. Mutual Exclusion
 *    - Only one thread should access or modify the buffer at a time.
 *    - Synchronization prevents race conditions and inconsistent data.
 * SYNCHRONIZATION MECHANISM
 * synchronized (data)
 * - Ensures that only one thread can enter the critical section at a time.
 * wait()
 * - Releases the lock and puts the current thread into the waiting state.
 * notify()/notifyAll()
 * - Wakes up waiting threads when buffer state changes.
 * ADVANTAGES
 * - Prevents data corruption.
 * - Avoids race conditions.
 * - Ensures efficient communication between threads.
 * - Provides controlled access to shared resources.
 * REAL-WORLD EXAMPLES
 * - Message Queues
 * - Order Processing Systems
 * - Task Scheduling Systems
 * - Printer Spooling
 * - Network Packet Processing
 * - Streaming Applications
 */
class SharedData {
    LinkedList<Integer> list = new LinkedList<>();
    int capacity = 2;
}

public class ProducerConsumerCode {
    public static void main(String[] args) throws InterruptedException {
        SharedData data = new SharedData();
        Producer p = new Producer(data);
        Consumer c = new Consumer(data);

        Thread producerThread = new Thread(() ->
        {
            try {
                p.produce();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        Thread consumerThread = new Thread(() ->
        {
            try {
                c.consume();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });
        producerThread.start();
        consumerThread.start();
        producerThread.join();
        consumerThread.join();
    }
}

class Producer {
    final SharedData data;

    public Producer(SharedData data) {
        this.data = data;
    }

    int count = 1;

    public void produce() throws InterruptedException {
        while (true) {
            synchronized (data) {
                if (data.list.size() == data.capacity) {
                    System.out.println("Buffer is full, consumer should process it");
                    data.notify();
                    data.wait();
                }
                System.out.println("Producer produced: " + count);
                data.list.add(count++);
                data.notify();
                Thread.sleep(1000);
            }
        }

    }
}

class Consumer {
    final SharedData data;

    public Consumer(SharedData data) {
        this.data = data;
    }

    public void consume() throws InterruptedException {

        while (true) {
            synchronized (data) {
                if (data.list.isEmpty()) {
                    System.out.println("Buffer is empty, producer should produce");
                    data.notify();
                    data.wait();
                }
                int removedElement = data.list.removeFirst();
                System.out.println("Consumed consumed: " + removedElement);
                data.notify();
                Thread.sleep(1000);
            }
        }
    }
}