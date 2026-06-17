package santaClaus;

public class Santa implements Runnable {

    private final SantasWorkshop workshop;

    public Santa(SantasWorkshop workshop) {
        this.workshop = workshop;
    }

    @Override
    public void run() {
        try {
            while (true) {
                workshop.santaWork();
            }
        } catch (Exception e) {
            System.out.println(Thread.currentThread().getName() + " exception," + e.getMessage());
        }
    }
}
