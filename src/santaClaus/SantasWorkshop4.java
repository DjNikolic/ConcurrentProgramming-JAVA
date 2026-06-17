//Phaser + ReentrantLock
package santaClaus;

import java.util.concurrent.Phaser;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class SantasWorkshop4 implements SantasWorkshop {

    private int reindeerCount = 0;
    private int elfCount = 0;

    private final ReentrantLock lock = new ReentrantLock(true);
    private final Condition santaCond = lock.newCondition();
    private final Condition elfEnterCond = lock.newCondition();

    private final Phaser elfPhaser = new Phaser(4);
    private final Phaser reindeerPhaser = new Phaser(10);

    @Override
    public void santaWork() throws Exception {
        boolean reindeerCase = false;
        lock.lock();
        try {
            while (reindeerCount < 9 && elfCount < 3) {
                santaCond.await();
            }
            reindeerCase = (reindeerCount == 9);
        } finally {
            lock.unlock();
        }
        if (reindeerCase) {
            reindeerPhaser.arriveAndAwaitAdvance();
            System.out.println(Thread.currentThread().getName() + " is preparing the sleds");
            Thread.sleep(200); // preparing the sleds
            System.out.println(Thread.currentThread().getName() + " finished preparing the sleds");
            reindeerPhaser.arriveAndAwaitAdvance();
            lock.lock();
            try {
                reindeerCount = 0;
            } finally {
                lock.unlock();
            }
        } else {
            elfPhaser.arriveAndAwaitAdvance();
            System.out.println(Thread.currentThread().getName() + " is helping the elves");
            Thread.sleep(300);
            System.out.println(Thread.currentThread().getName() + " finished helping the elves");
            elfPhaser.arriveAndAwaitAdvance();
            elfPhaser.bulkRegister(3);
            lock.lock();
            try {
                elfCount = 0;
                elfEnterCond.signalAll();
            } finally {
                lock.unlock();
            }
        }
    }

    @Override
    public void elfNeedsHelp() throws Exception {
        lock.lock();
        try {
            while (elfCount == 3) {
                elfEnterCond.await();
            }
            elfCount++;
            if (elfCount == 3) {
                System.out.println("3 elves want help");
                santaCond.signal();
            }
        } finally {
            lock.unlock();
        }
        elfPhaser.arriveAndAwaitAdvance(); // waiting on Santa
        elfPhaser.arriveAndAwaitAdvance(); // waiting until Santa helps
        elfPhaser.arriveAndDeregister();
    }

    @Override
    public void reindeerIsReady() throws Exception {
        lock.lock();
        try {
            reindeerCount++;
            if (reindeerCount == 9) {
                System.out.println("All 9 rendeers are ready");
                santaCond.signal();
            }
        } finally {
            lock.unlock();
        }
        reindeerPhaser.arriveAndAwaitAdvance(); // svi zajedno ulazimo kod dedamraza
        reindeerPhaser.arriveAndAwaitAdvance(); // svi zajeno izlazimo kad je gotovo
        Thread.sleep(500); // riding()
    }
}
