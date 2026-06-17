package santaClaus;

import java.util.Random;

public class Elf implements Runnable {

    private final SantasWorkshop workshop;
    private final Random random = new Random();

    public Elf(SantasWorkshop workshop) {
        this.workshop = workshop;
    }

    @Override
    public void run() {
        try {
            while (true) {
                Thread.sleep(random.nextInt(1000)); // work()
                System.out.println(Thread.currentThread().getName() + " needs Santas help");
                workshop.elfNeedsHelp();
                System.out.println(Thread.currentThread().getName() + " got back to work");
            }
        } catch (Exception e) {
            System.out.println(Thread.currentThread().getName() + " exception," + e.getMessage());
        }
    }
}
