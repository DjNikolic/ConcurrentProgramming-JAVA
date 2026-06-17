// ReentrantReadWriteLock - fair
package readerWriter;

import java.util.concurrent.locks.ReentrantReadWriteLock;

public class SharedResource3 implements SharedResource {

    private int data = 0;

    private final ReentrantReadWriteLock lock = new ReentrantReadWriteLock(true);

    @Override
    public int read() throws InterruptedException {
        lock.readLock().lock();

        try {
            System.out.println(Thread.currentThread().getName() + " has started reading");
            int value = data;
            Thread.sleep(200);
            return value;

        } finally {
            lock.readLock().unlock();
        }
    }

    @Override
    public void write(int value) throws InterruptedException {
        lock.writeLock().lock();

        try {
            System.out.println(Thread.currentThread().getName() + " has started writing");
            data = value;
            Thread.sleep(300);

        } finally {
            lock.writeLock().unlock();
        }
    }
}
