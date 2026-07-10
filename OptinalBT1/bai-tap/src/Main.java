public class Main {
    public static void main(String[] args) throws Exception {
        Runnable lazyPrime = new LazyPrimeFactorization();
        Runnable optimizedPrime = new OptimizedPrimeFactorization();

        Thread lazyThread = new Thread(lazyPrime);
        Thread optimizedThread = new Thread(optimizedPrime);

        System.out.println("Các số nguyên tố từ 0 -> 1000 : ");
        lazyThread.start();
        optimizedThread.start();
    }
}
