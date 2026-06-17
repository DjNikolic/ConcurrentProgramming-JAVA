package rollerCoaster;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println();
        System.out.print("Enter the number of passengers: ");
        int passengers = scanner.nextInt();
        System.out.print("Enter the roller coasters capacity: ");
        int capacity = scanner.nextInt();

        System.out.println("Choose implemetation:");
        System.out.println("1 - Semaphore + AtomicInteger");
        System.out.println("2 - Phaser + Semaphore");
        System.out.println("3 - CyclicBarrier");
        System.out.println("4 - CountDownLatch + Semaphore");
        System.out.println("5 - ReentrantLock");
        int number = scanner.nextInt();

        RollerCoaster rollerCoaster;
        switch (number) {
            case 1:
                rollerCoaster = new RollerCoaster1(capacity);
                break;
            case 2:
                rollerCoaster = new RollerCoaster2(capacity);
                break;
            case 3:
                rollerCoaster = new RollerCoaster3(capacity);
                break;
            case 4:
                rollerCoaster = new RollerCoaster4(capacity);
                break;
            case 5:
                rollerCoaster = new RollerCoaster5(capacity);
                break;
            default:
                System.out.println("Invalid choise.");
                scanner.close();
                return;
        }
        scanner.close();

        for (int i = 0; i < passengers; i++) {
            Thread t = new Thread(new Passenger(rollerCoaster));
            t.setName("Passenger " + i + " :");
            t.start();
        }
    }
}
