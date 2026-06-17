// CyclicBarrier
package rollerCoaster;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.Semaphore;

public class RollerCoaster3 extends RollerCoaster {

    private final Semaphore barSem = new Semaphore(getCapacity());
    private final CyclicBarrier cycBarEnter = new CyclicBarrier(getCapacity() + 1);
    private final CyclicBarrier cycBarExit = new CyclicBarrier(getCapacity() + 1);

    public RollerCoaster3(int capacity) {
        super(capacity);
        startRideThread();
    }

    private void startRideThread() {
        Thread car = new Thread(() -> {
            while (true) {
                try {
                    cycBarEnter.await();
                    System.out.println("All passengers border the ride");
                    ride();
                    cycBarExit.await();
                    System.out.println("All passengers got off the ride");
                } catch (Exception e) {
                    System.out.println(Thread.currentThread().getName() + " exception," + e.getMessage());
                }
            }
        });
        car.start();
    }

    @Override
    public void boardRide() throws InterruptedException {
        barSem.acquire();
        try {
            cycBarEnter.await();
        } catch (BrokenBarrierException e) {
            System.out.println(Thread.currentThread().getName() + " exception," + e.getMessage());
        }
    }

    @Override
    public void leaveRide() throws InterruptedException {
        try {
            cycBarExit.await();
        } catch (BrokenBarrierException e) {
            System.out.println(Thread.currentThread().getName() + " exception," + e.getMessage());
        }
        barSem.release();
    }
}
