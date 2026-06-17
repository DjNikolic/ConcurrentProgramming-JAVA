// Semaphore
package producerConsumer;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.Semaphore;

public class Work4 implements Work {

    private final Queue<Integer> buffer = new LinkedList<>();

    private final Semaphore mutex;
    private final Semaphore full;
    private final Semaphore empty;

    public Work4(int capacity) {
        mutex = new Semaphore(1);
        full = new Semaphore(0);
        if (capacity > 0) {
            empty = new Semaphore(capacity);
        } else {
            empty = new Semaphore(1);
        }
    }

    @Override
    public void produce(int value) throws InterruptedException {
        empty.acquire();
        mutex.acquire();
        buffer.add(value);
        mutex.release();
        full.release();
    }

    @Override
    public int consume() throws InterruptedException {
        int value;
        full.acquire();
        mutex.acquire();
        value = buffer.poll();
        mutex.release();
        empty.release();
        return value;
    }
}
