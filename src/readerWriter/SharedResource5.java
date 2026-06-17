// StampedLock - optimisticRead()
package readerWriter;

import java.util.concurrent.locks.StampedLock;

public class SharedResource5 implements SharedResource {

    private int data = 0;

    private final StampedLock lock = new StampedLock();

    @Override
    public int read() throws InterruptedException {
        long stamp = lock.tryOptimisticRead();

        System.out.println(Thread.currentThread().getName() + " has started reading");
        int value = data;
        Thread.sleep(200);

        if (!lock.validate(stamp)) {
            try {
                stamp = lock.readLock();
                value = data;

            } finally {
                lock.unlockRead(stamp);
            }
        }
        return value;
    }

    @Override
    public void write(int value) throws InterruptedException {
        long stamp = lock.writeLock();

        try {
            System.out.println(Thread.currentThread().getName() + " has started writing");
            data = value;
            Thread.sleep(300);

        } finally {
            lock.unlockWrite(stamp);
        }
    }
}
