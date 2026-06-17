//Virtual Threads
package producerConsumer;

public class GenerateThreads3 implements GenerateThreads {

    @Override
    public void generate(Work work, int producers, int consumers) {
        for (int i = 0; i < producers; i++) {
            Thread t = Thread.ofVirtual().unstarted(new Producer((Producing) work));
            t.setName("Producer " + i + " :");
            t.start();
        }
        for (int i = 0; i < consumers; i++) {
            Thread t = Thread.ofVirtual().unstarted(new Consumer((Consuming) work));
            t.setName("Consumer " + i + " :");
            t.start();
        }
        try {
            Thread.sleep(Long.MAX_VALUE);
        } catch (InterruptedException e) {
            System.out.println(Thread.currentThread().getName() + " has been interrupted");
        }
    }
}
