class BlockCount {
    int count = 0;

    public void incCount() {
        // block level synchronization
        synchronized (this) {
            this.count++;
            System.out.println(Thread.currentThread().getName() + " thread increments count value");
        }
    }

    public int getCount() {
        return count;
    }

}

public class BlockSynchronization {
    public static void main(String[] args) throws InterruptedException {
        BlockCount blockCount = new BlockCount();
        System.out.println("Initial value of count: " + blockCount.getCount());
        Thread t1 = new Thread(blockCount::incCount);
        Thread t2 = new Thread(blockCount::incCount);

        t1.start();
        t1.join();
        t2.start();
        t2.join();
        System.out.println("Final value of count: " + blockCount.getCount());
    }
}
