package readerWriter;

import java.util.Random;

public class Writer implements Runnable {

    private final Random random = new Random();
    private final SharedResource sharedResource;
    private int data;

    public Writer(SharedResource sharedResource) {
        this.sharedResource = sharedResource;
    }

    @Override
    public void run() {
        try {
            while (true) {
                Thread.sleep(random.nextInt(1000));
                data = random.nextInt(1000);
                System.out.println(Thread.currentThread().getName() + " wants to write");
                sharedResource.write(data);
                System.out.println(Thread.currentThread().getName() + " has finished writing (" + data + ")");
            }
        } catch (InterruptedException e) {
            System.out.println(Thread.currentThread().getName() + " has been interrupted");
            Thread.currentThread().interrupt();
        }
    }
}
