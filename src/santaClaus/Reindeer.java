package santaClaus;

import java.util.Random;

public class Reindeer implements Runnable {

    private final SantasWorkshop workshop;
    private final Random random = new Random();

    public Reindeer(SantasWorkshop workshop) {
        this.workshop = workshop;
    }

    @Override
    public void run() {
        try {
            while (true) {
                Thread.sleep(random.nextInt(1000)); // rest()
                System.out.println(Thread.currentThread().getName() + " is ready for delivery");
                workshop.reindeerIsReady();
                System.out.println(Thread.currentThread().getName() + " is back from delivery");
            }
        } catch (Exception e) {
            System.out.println(Thread.currentThread().getName() + " exception," + e.getMessage());
        }
    }
}
