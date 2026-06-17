//ExecutorService
package producerConsumer;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class GenerateThreads2 implements GenerateThreads {

    @Override
    public void generate(Work work, int producers, int consumers) {
        ExecutorService executor = Executors.newFixedThreadPool(producers + consumers);
        for (int i = 0; i < producers; i++) {
            executor.submit(new Producer((Producing) work));
        }
        for (int i = 0; i < consumers; i++) {
            executor.submit(new Consumer((Consuming) work));
        }
    }
}
