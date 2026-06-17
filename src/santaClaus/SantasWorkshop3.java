//CyclicBarrier + ReentrantLock
package santaClaus;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.locks.ReentrantLock;

public class SantasWorkshop3 implements SantasWorkshop {

    private boolean reindeersReady = false;
    private boolean elvesReady = false;
    private int elfCount = 0;

    private final ReentrantLock lock = new ReentrantLock(true);
    private final Condition santaCond = lock.newCondition();
    private final Condition reindeerCond = lock.newCondition();
    private final Condition elfCond = lock.newCondition();
    private final Condition elfEnterCond = lock.newCondition();

    private final CyclicBarrier elfEnterCyclicBar = new CyclicBarrier(3, () -> {
        lock.lock();
        try {
            elvesReady = true;
            santaCond.signal();
        } finally {
            lock.unlock();
        }
    });

    private final CyclicBarrier elfExitCyclicBar = new CyclicBarrier(3, () -> {
        lock.lock();
        try {
            elfCount = 0;
            elfEnterCond.signalAll();
        } finally {
            lock.unlock();
        }
    });

    private final CyclicBarrier reindeerCyclicBar = new CyclicBarrier(9, () -> {
        lock.lock();
        try {
            reindeersReady = true;
            santaCond.signal();
        } finally {
            lock.unlock();
        }
    });

    @Override
    public void santaWork() throws InterruptedException {
        boolean reindeerCase = false;
        lock.lock();
        try {
            while (!reindeersReady && !elvesReady) {
                santaCond.await();
            }
            reindeerCase = reindeersReady;
        } finally {
            lock.unlock();
        }
        if (reindeerCase) {
            System.out.println(Thread.currentThread().getName() + " is preparing the sleds");
            Thread.sleep(200); // preparing the sleds
            System.out.println(Thread.currentThread().getName() + " finished preparing the sleds");
            lock.lock();
            try {
                reindeersReady = false;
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
                elvesReady = false;
                elfCond.signalAll();
            } finally {
                lock.unlock();
            }
        }
    }

    @Override
    public void elfNeedsHelp() throws InterruptedException, BrokenBarrierException {
        lock.lock();
        try {
            while (elfCount == 3) {
                elfEnterCond.await();
            }
            elfCount++;
        } finally {
            lock.unlock();
        }
        elfEnterCyclicBar.await();
        lock.lock();
        try {
            while (elvesReady) {
                elfCond.await(); // waiting for Santa to prepare sleads
            }
        } finally {
            lock.unlock();
        }
        elfExitCyclicBar.await();
    }

    @Override
    public void reindeerIsReady() throws InterruptedException, BrokenBarrierException {
        reindeerCyclicBar.await();
        lock.lock();
        try {
            while (reindeersReady) {
                reindeerCond.await(); // waiting for Santa to prepare sleads
            }
        } finally {
            lock.unlock();
        }
        Thread.sleep(500); // riding()
    }
}
