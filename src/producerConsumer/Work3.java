// ReentrantLock + Condition
package producerConsumer;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class Work3 implements Work {

    private final Queue<Integer> buffer = new LinkedList<>();
    private final int capacity;

    private final ReentrantLock lock = new ReentrantLock(true);
    private final Condition notFull = lock.newCondition();
    private final Condition notEmpty = lock.newCondition();

    public Work3(int capacity) {
        if (capacity > 0) {
            this.capacity = capacity;
        } else {
            this.capacity = 1;
        }
    }

    @Override
    public void produce(int value) throws InterruptedException {
        lock.lock();
        try {
            while (buffer.size() == capacity) {
                notFull.await();
            }
            buffer.add(value);
        } finally {
            notEmpty.signal();
            lock.unlock();
        }
    }

    @Override
    public int consume() throws InterruptedException {
        int value;
        lock.lock();
        try {
            while (buffer.size() == 0) {
                notEmpty.await();
            }
            value = buffer.poll();
        } finally {
            notEmpty.signal();
            lock.unlock();
        }
        return value;
    }
}
