// StampedLock - klasican ReadWrite
package readerWriter;

import java.util.concurrent.locks.StampedLock;

public class SharedResource4 implements SharedResource {

    private int data = 0;

    private final StampedLock lock = new StampedLock();

    @Override
    public int read() throws InterruptedException {
        long stamp = lock.readLock();

        try {
            System.out.println(Thread.currentThread().getName() + " has started reading");
            int value = data;
            Thread.sleep(200);
            return value;

        } finally {
            lock.unlockRead(stamp);
        }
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
