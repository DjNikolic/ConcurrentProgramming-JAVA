// Phaser + Semaphore
package rollerCoaster;

import java.util.concurrent.Phaser;
import java.util.concurrent.Semaphore;

public class RollerCoaster2 extends RollerCoaster {

    private Semaphore barSem = new Semaphore(getCapacity());
    private final Phaser phaser = new Phaser(getCapacity() + 1) {
        @Override
        protected boolean onAdvance(int phase, int registeredParties) {
            switch (phase % 3) {
                case 0:
                    System.out.println("All passengers border the ride");
                    break;
                case 2:
                    System.out.println("All passengers got off the ride");
                    break;
            }
            return false;
        };
    };

    public RollerCoaster2(int capacity) {
        super(capacity);
        startRideThread();
    }

    private void startRideThread() {
        Thread car = new Thread(() -> {
            while (true) {
                phaser.arriveAndAwaitAdvance();
                ride();
                phaser.arriveAndAwaitAdvance();
                phaser.arriveAndAwaitAdvance();
            }
        });
        car.start();
    }

    @Override
    public void boardRide() throws InterruptedException {
        barSem.acquire();
        phaser.arriveAndAwaitAdvance(); // cekamo broj putnika da se zapocne voznja
    }

    @Override
    public void leaveRide() throws InterruptedException {
        phaser.arriveAndAwaitAdvance(); // cekamo svi da se voznja izvrsi
        phaser.arriveAndAwaitAdvance();
        barSem.release();

    }
}
