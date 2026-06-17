package readerWriter;

import java.util.Random;

public class Reader implements Runnable {

    private final Random random = new Random();
    private final SharedResource sharedResource;
    private int data;

    public Reader(SharedResource sharedResource) {
        this.sharedResource = sharedResource;
    }

    @Override
    public void run() {
        try {
            while (true) {
                Thread.sleep(random.nextInt(1000));
                System.out.println(Thread.currentThread().getName() + " wants to read");
                data = sharedResource.read();
                System.out.println(Thread.currentThread().getName() + " has finished reading (" + data + ")");
            }
        } catch (InterruptedException e) {
            System.out.println(Thread.currentThread().getName() + " has been interrupted");
            Thread.currentThread().interrupt();
        }
    }
}
