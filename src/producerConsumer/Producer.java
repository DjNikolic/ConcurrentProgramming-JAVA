package producerConsumer;

import java.util.Random;

public class Producer implements Runnable {

    private final Producing work;
    private final Random random = new Random();

    public Producer(Producing work) {
        this.work = work;
    }

    @Override
    public void run() {
        try {
            while (true) {
                int value = random.nextInt(1000);
                work.produce(value);
                System.out.println(Thread.currentThread().getName() + " has produced an item " + value);
                Thread.sleep(random.nextInt(1000));
            }
        } catch (InterruptedException e) {
            System.out.println(Thread.currentThread().getName() + " has been interrupted");
        }
    }

}
