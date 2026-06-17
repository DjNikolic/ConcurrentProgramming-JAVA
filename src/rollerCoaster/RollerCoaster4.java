//CountDownLatch + Semaphore
package rollerCoaster;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Semaphore;

public class RollerCoaster4 extends RollerCoaster {

    private final Semaphore barSem = new Semaphore(getCapacity());
    private volatile CountDownLatch latchEnter = new CountDownLatch(getCapacity());
    private volatile CountDownLatch latchRideEnd = new CountDownLatch(1);
    private volatile CountDownLatch latchExit = new CountDownLatch(getCapacity());

    public RollerCoaster4(int capacity) {
        super(capacity);
        startRideThread();
    }

    private void startRideThread() {
        Thread car = new Thread(() -> {
            while (true) {
                try {
                    latchEnter.await();
                    System.out.println("All passengers borded the ride");
                    ride();
                    latchRideEnd.countDown();
                    latchExit.await();
                    System.out.println("All passengers got off the ride");
                    latchEnter = new CountDownLatch(getCapacity());
                    latchRideEnd = new CountDownLatch(1);
                    latchExit = new CountDownLatch(getCapacity());
                    barSem.release(getCapacity());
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
        latchEnter.countDown();
    }

    @Override
    public void leaveRide() throws InterruptedException {
        latchRideEnd.await();
        latchExit.countDown();
    }
}
