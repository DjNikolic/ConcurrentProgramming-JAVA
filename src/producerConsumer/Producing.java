package producerConsumer;

public interface Producing {

    public void produce(int value) throws InterruptedException;
}
