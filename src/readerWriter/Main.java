package readerWriter;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println();
        System.out.print("Enter the number of readers: ");
        int readers = scanner.nextInt();
        System.out.print("Enter the number of writers: ");
        int writers = scanner.nextInt();

        System.out.println("Choose implemetation:");
        System.out.println("1 - synchronized + wait()/notifyAll() - writer priority");
        System.out.println("2 - synchronized + wait()/notifyAll() + AtomicInteger - reader priority");
        System.out.println("3 - ReentrantReadWriteLock - fair");
        System.out.println("4 - StampedLock - klasican ReadWrite");
        System.out.println("5 - StampedLock - optimisticRead()");
        int number = scanner.nextInt();

        SharedResource sharedResource;
        switch (number) {
            case 1:
                sharedResource = new SharedResource1();
                break;
            case 2:
                sharedResource = new SharedResource2();
                break;
            case 3:
                sharedResource = new SharedResource3();
                break;
            case 4:
                sharedResource = new SharedResource4();
                break;
            case 5:
                sharedResource = new SharedResource5();
                break;
            default:
                System.out.println("Invalid choise.");
                scanner.close();
                return;
        }
        scanner.close();

        for (int i = 0; i < readers; i++) {
            Thread t = new Thread(new Reader(sharedResource));
            t.setName("Reader " + i + " :");
            t.start();
        }
        for (int i = 0; i < writers; i++) {
            Thread t = new Thread(new Writer(sharedResource));
            t.setName("Writer " + i + " :");
            t.start();
        }
    }
}
