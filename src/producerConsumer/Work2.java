// BlockingQueue
package producerConsumer;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class Work2 implements Work {

    private final BlockingQueue<Integer> buffer;
    private final int capacity;

    public Work2(int capacity) {
        if (capacity > 0) {
            this.capacity = capacity;
        } else {
            this.capacity = 1;
        }
        buffer = new ArrayBlockingQueue<>(this.capacity);
    }

    @Override
    public void produce(int value) throws InterruptedException {
        buffer.put(value);
    }

    @Override
    public int consume() throws InterruptedException {
        return buffer.take();
    }
}
