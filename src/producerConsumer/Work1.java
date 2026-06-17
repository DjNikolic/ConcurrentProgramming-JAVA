// synchronized + wait/notifyAll
package producerConsumer;

import java.util.LinkedList;
import java.util.Queue;

public class Work1 implements Work {

    private final Queue<Integer> buffer = new LinkedList<>();
    private final int capacity;

    public Work1(int capacity) {
        if (capacity > 0) {
            this.capacity = capacity;
        } else {
            this.capacity = 1;
        }
    }

    @Override
    public void produce(int value) throws InterruptedException {
        synchronized (this) {
            while (buffer.size() == capacity) {
                this.wait();
            }
            buffer.add(value);
            this.notifyAll();
        }
    }

    @Override
    public int consume() throws InterruptedException {
        int value;
        synchronized (this) {
            while (buffer.size() == 0) {
                this.wait();
            }
            value = buffer.poll();
            this.notifyAll();
        }
        return value;
    }
}
