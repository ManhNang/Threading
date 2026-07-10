public class Main {
    public static void main(String[] args) {
        Thread oddThread = new OddThread();
        Thread evenThread = new EvenThread();

        try {
            oddThread.start();
            oddThread.join();
            evenThread.start();
        } catch (InterruptedException e) {
            System.out.println("Thread bị ngắt quãng!");
        }

    }
}
