package readerWriter;

public interface SharedResource {

    public int read() throws InterruptedException;

    public void write(int value) throws InterruptedException;
}
