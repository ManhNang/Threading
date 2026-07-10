public class Main {
    public static void main(String[] args) {
        Thread oddThread = new OddThread();
        Thread evenThread = new EvenThread();

        oddThread.start();
        try {
            oddThread.join();
        } catch (InterruptedException e) {
            System.out.println("Thread bị ngắt quãng!");
        }
        evenThread.start();
    }
}
