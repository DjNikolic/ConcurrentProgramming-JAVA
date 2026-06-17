// synchronized + wait()/notifyAll() - writer priority
package readerWriter;

public class SharedResource1 implements SharedResource {

    private int data = 0;

    private boolean isWriter = false;
    private int countReaders = 0;
    private int countWritersWaiting = 0;

    @Override
    public int read() throws InterruptedException {
        synchronized (this) {
            while (isWriter || countWritersWaiting > 0) {
                wait();
            }
            countReaders++;
        }

        System.out.println(Thread.currentThread().getName() + " has started reading");
        int value = data;
        Thread.sleep(200);

        synchronized (this) {
            countReaders--;
            if (countReaders == 0) {
                notifyAll();
            }
        }

        return value;
    }

    @Override
    public void write(int value) throws InterruptedException {
        synchronized (this) {
            countWritersWaiting++;
            while (isWriter || countReaders > 0) {
                wait();
            }
            countWritersWaiting--;
            isWriter = true;
        }

        System.out.println(Thread.currentThread().getName() + " has started writing");
        data = value;
        Thread.sleep(300);

        synchronized (this) {
            isWriter = false;
            notifyAll();
        }
    }
}
