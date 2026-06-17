//ReentrantLock
package santaClaus;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class SantasWorkshop2 implements SantasWorkshop {

    private boolean santaDoneE = false;
    private boolean santaDoneR = false;

    private int reindeerCount = 0;
    private int elfCount = 0;

    private final ReentrantLock lock = new ReentrantLock(true);
    private final Condition santaCond = lock.newCondition();
    private final Condition elfEnterCond = lock.newCondition();
    private final Condition elfExitCond = lock.newCondition();
    private final Condition reindeerCond = lock.newCondition();

    @Override
    public void santaWork() throws InterruptedException {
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
            System.out.println(Thread.currentThread().getName() + " is preparing the sleds");
            Thread.sleep(200); // preparing the sleds
            System.out.println(Thread.currentThread().getName() + " finished preparing the sleds");
            lock.lock();
            try {
                santaDoneR = true;
                reindeerCond.signalAll();
            } finally {
                lock.unlock();
            }
        } else {
            System.out.println(Thread.currentThread().getName() + " is helping the elves");
            Thread.sleep(300);
            System.out.println(Thread.currentThread().getName() + " finished helping the elves");
            lock.lock();
            try {
                santaDoneE = true;
                elfExitCond.signalAll();
            } finally {
                lock.unlock();
            }
        }
    }

    @Override
    public void elfNeedsHelp() throws InterruptedException {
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
            while (!santaDoneE) {
                elfExitCond.await();
            }
            elfCount--;
            if (elfCount == 0) {
                santaDoneE = false;
                elfEnterCond.signalAll();
            }
        } finally {
            lock.unlock();
        }
    }

    @Override
    public void reindeerIsReady() throws InterruptedException {
        lock.lock();
        try {
            reindeerCount++;
            if (reindeerCount == 9) {
                System.out.println("All 9 rendeers are ready");
                santaCond.signal();
            }
            while (!santaDoneR) {
                reindeerCond.await(); // waiting for Santa to prepare sleads
            }
            reindeerCount--;
            if (reindeerCount == 0) {
                santaDoneR = false;
                reindeerCond.signalAll();
            }
        } finally {
            lock.unlock();
        }
        Thread.sleep(500); // riding()
        lock.lock();
        try {
            while (santaDoneR) {
                reindeerCond.await();
            }
        } finally {
            lock.unlock();
        }
    }
}
