// normal 
package producerConsumer;

public class GenerateThreads1 implements GenerateThreads {

    @Override
    public void generate(Work work, int producers, int consumers) {
        for (int i = 0; i < producers; i++) {
            Thread t = new Thread(new Producer((Producing) work));
            t.setName("Producer " + i + " :");
            t.start();
        }
        for (int i = 0; i < consumers; i++) {
            Thread t = new Thread(new Consumer((Consuming) work));
            t.setName("Consumer " + i + " :");
            t.start();
        }
    }
}
