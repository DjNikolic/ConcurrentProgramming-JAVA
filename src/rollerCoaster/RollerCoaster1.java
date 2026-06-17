// Semaphore + AtomicInteger
package rollerCoaster;

import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicInteger;

public class RollerCoaster1 extends RollerCoaster {

    private final Semaphore barSemEnter = new Semaphore(getCapacity());
    private final Semaphore barSemExit = new Semaphore(0);
    private AtomicInteger passengersCnt = new AtomicInteger(0);

    public RollerCoaster1(int capacity) {
        super(capacity);
    }

    @Override
    public void boardRide() throws InterruptedException {
        barSemEnter.acquire();
        if (passengersCnt.incrementAndGet() == getCapacity()) {
            System.out.println("All passengers border the ride");
            ride();
            barSemExit.release(getCapacity());
        }
    }

    @Override
    public void leaveRide() throws InterruptedException {
        barSemExit.acquire();
        if (passengersCnt.decrementAndGet() == 0) {
            System.out.println("All passengers got off the ride");
            barSemEnter.release(getCapacity());
        }
    }
}
