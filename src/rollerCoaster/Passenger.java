package rollerCoaster;

import java.util.Random;

public class Passenger implements Runnable {

    private final RollerCoaster rollerCoaster;
    private final Random random = new Random();

    public Passenger(RollerCoaster rollerCoaster) {
        this.rollerCoaster = rollerCoaster;
    }

    @Override
    public void run() {
        try {
            while (true) {
                Thread.sleep(random.nextLong(1000)); // walkAround()
                System.out.println(Thread.currentThread().getName() + " wants to board the ride");
                rollerCoaster.boardRide();
                // Thread.sleep(300); // ride() - ne smo putnik da simulira voznju
                rollerCoaster.leaveRide();
            }
        } catch (Exception e) {
            System.out.println(Thread.currentThread().getName() + " exception," + e.getMessage());
        }
    }
}
