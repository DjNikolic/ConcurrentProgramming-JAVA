package producerConsumer;

import java.util.Random;

public class Consumer implements Runnable {

    private final Consuming work;
    private final Random random = new Random();

    public Consumer(Consuming work) {
        this.work = work;
    }

    @Override
    public void run() {
        try {
            while (true) {
                int value = work.consume();
                System.out.println(Thread.currentThread().getName() + " has consumed an item " + value);
                Thread.sleep(random.nextInt(1000));
            }
        } catch (InterruptedException e) {
            System.out.println(Thread.currentThread().getName() + " has been interrupted");
        }
    }

}
