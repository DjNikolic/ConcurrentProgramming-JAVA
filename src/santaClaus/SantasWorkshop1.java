// Semaphore
package santaClaus;

import java.util.concurrent.Semaphore;

public class SantasWorkshop1 implements SantasWorkshop {

    int reindeerCount = 0;
    int elfCount = 0;

    Semaphore mutex = new Semaphore(1);
    Semaphore santaSem = new Semaphore(0);
    Semaphore reindeerSem = new Semaphore(0);
    Semaphore elfBarEnter = new Semaphore(3);
    Semaphore elfBarExit = new Semaphore(0);

    @Override
    public void santaWork() throws InterruptedException {
        santaSem.acquire();
        mutex.acquire();
        if (reindeerCount == 9) {
            reindeerCount = 0;
            mutex.release();
            System.out.println(Thread.currentThread().getName() + " is preparing the sleds");
            Thread.sleep(200); // preparing the sleds
            System.out.println(Thread.currentThread().getName() + " finished preparing the sleds");
            reindeerSem.release(9);
        } else {
            mutex.release();
            System.out.println(Thread.currentThread().getName() + " is helping the elves");
            Thread.sleep(300);
            System.out.println(Thread.currentThread().getName() + " finished helping the elves");
            elfBarExit.release(3);
        }
    }

    @Override
    public void elfNeedsHelp() throws InterruptedException {
        elfBarEnter.acquire();
        mutex.acquire();
        elfCount++;
        if (elfCount == 3) {
            mutex.release();
            System.out.println("3 elves want help");
            santaSem.release();
        } else {
            mutex.release();
        }
        elfBarExit.acquire(); // waiting for Santa to help
        mutex.acquire();
        elfCount--;
        if (elfCount == 0) {
            elfBarEnter.release(3);
        }
        mutex.release();
    }

    @Override
    public void reindeerIsReady() throws InterruptedException {
        mutex.acquire();
        reindeerCount++;
        if (reindeerCount == 9) {
            mutex.release();
            System.out.println("All 9 rendeers are ready");
            santaSem.release();
        } else {
            mutex.release();
        }
        reindeerSem.acquire(); // waiting for Santa to prepare sleads
        Thread.sleep(500); // riding()
    }
}
