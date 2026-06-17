package santaClaus;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Choose implemetation:");
        System.out.println("1 - Semaphore");
        System.out.println("2 - ReentrantLock");
        System.out.println("3 - CyclicBarrier + ReentrantLock");
        System.out.println("4 - Phaser + ReentrantLock");
        int number = scanner.nextInt();

        SantasWorkshop workshop;
        switch (number) {
            case 1:
                workshop = new SantasWorkshop1();
                break;
            case 2:
                workshop = new SantasWorkshop2();
                break;
            case 3:
                workshop = new SantasWorkshop3();
                break;
            case 4:
                workshop = new SantasWorkshop4();
                break;
            default:
                System.out.println("Invalid choise.");
                scanner.close();
                return;
        }
        scanner.close();

        Thread t = new Thread(new Santa(workshop));
        t.setName("Santa Claus");
        t.start();
        for (int i = 1; i < 11; i++) {
            t = new Thread(new Elf(workshop));
            t.setName("Elf " + i + " :");
            t.start();
        }
        for (int i = 1; i < 10; i++) {
            t = new Thread(new Reindeer(workshop));
            t.setName("Reindeer " + i + " :");
            t.start();
        }
    }
}
