package producerConsumer;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of producers: ");
        int producers = scanner.nextInt();
        System.out.print("Enter the number of consumers: ");
        int consumers = scanner.nextInt();
        System.out.print("Enter the buffer size: ");
        int size = scanner.nextInt();

        System.out.println("Choose implemetation:");
        System.out.println("1 - synchronized + wait/notifyAll");
        System.out.println("2 - BlockingQueue");
        System.out.println("3 - ReentrantLock + Condition");
        System.out.println("4 - Semaphore");
        int number = scanner.nextInt();

        Work work;
        switch (number) {
            case 1:
                work = new Work1(size);
                break;
            case 2:
                work = new Work2(size);
                break;
            case 3:
                work = new Work3(size);
                break;
            case 4:
                work = new Work4(size);
                break;
            default:
                System.out.println("Invalid choise.");
                scanner.close();
                return;
        }

        System.out.println("Choose thread generetion:");
        System.out.println("1 - Thread");
        System.out.println("2 - ThreadPool");
        System.out.println("3 - Task");
        number = scanner.nextInt();
        scanner.close();

        GenerateThreads generator;
        switch (number) {
            case 1:
                generator = new GenerateThreads1();
                break;
            case 2:
                generator = new GenerateThreads2();
                break;
            case 3:
                generator = new GenerateThreads3();
                break;
            default:
                System.out.println("Invalid choise.");
                return;
        }

        generator.generate(work, producers, consumers);
    }
}
