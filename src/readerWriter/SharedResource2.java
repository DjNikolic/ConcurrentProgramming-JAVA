// synchronized + wait()/notifyAll() + AtomicInteger - reader priority
package readerWriter;

import java.util.concurrent.atomic.AtomicInteger;

public class SharedResource2 implements SharedResource {

    private int data = 0;

    private boolean isWriter = false;
    private final AtomicInteger countReaders = new AtomicInteger(0);

    @Override
    public int read() throws InterruptedException {
        synchronized (this) {
            while (isWriter) {
                wait();
            }
            countReaders.incrementAndGet();
        }

        System.out.println(Thread.currentThread().getName() + " has started reading");
        int value = data;
        Thread.sleep(200);

        if (countReaders.decrementAndGet() == 0) {
            synchronized (this) {
                notifyAll();
            }
        }

        return value;
    }

    @Override
    public void write(int value) throws InterruptedException {
        synchronized (this) {
            while (isWriter || countReaders.get() > 0) {
                wait();
            }
            isWriter = true;
        }

        System.out.println(Thread.currentThread().getName() + " has started writing");
        data = value;
        Thread.sleep(300);

        synchronized (this) {
            isWriter = false;
            notifyAll();
        }
    }
}
