//ReentrantLock
package rollerCoaster;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class RollerCoaster5 extends RollerCoaster {

    private final ReentrantLock lock = new ReentrantLock(true);
    private final Condition canBoard = lock.newCondition();
    private final Condition canLeave = lock.newCondition();

    private int boarded = 0;
    private boolean boardingOpen = true;
    private boolean rideFinished = false;

    public RollerCoaster5(int capacity) {
        super(capacity);
    }

    @Override
    public void boardRide() throws InterruptedException {
        boolean isLastPassenger = false;

        lock.lock();
        try {
            while (!boardingOpen || boarded == getCapacity()) {
                canBoard.await();
            }
            boarded++;
            if (boarded == getCapacity()) {
                boardingOpen = false;
                isLastPassenger = true;
            }
        } finally {
            lock.unlock();
        }

        if (isLastPassenger) {
            System.out.println("All passengers boarder the ride");
            ride();

            lock.lock();
            try {
                rideFinished = true;
                canLeave.signalAll();
            } finally {
                lock.unlock();
            }
        }
    }

    @Override
    public void leaveRide() throws InterruptedException {
        lock.lock();
        try {
            while (!rideFinished) { // neki uslov
                canLeave.await();
            }
            boarded--;
            if (boarded == 0) {
                System.out.println("All passengers got off the ride");
                boardingOpen = true;
                rideFinished = false;
                canBoard.signalAll();
            }
        } finally {
            lock.unlock();
        }
    }
}
