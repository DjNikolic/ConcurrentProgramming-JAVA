package rollerCoaster;

public abstract class RollerCoaster {

    private final int capacity;

    public int getCapacity() {
        return capacity;
    }

    public RollerCoaster(int capacity) {
        this.capacity = capacity;
    }

    protected void ride() {
        try {
            System.out.println("The ride has started");
            Thread.sleep(300);
            System.out.println("The ride has finished");
        } catch (Exception e) {
            System.out.println(Thread.currentThread().getName() + " exception," + e.getMessage());
        }
    }

    public abstract void boardRide() throws InterruptedException;

    public abstract void leaveRide() throws InterruptedException;
}
