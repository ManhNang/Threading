public class LazyPrimeFactorization implements Runnable {
    @Override
    public void run() {
        try {
            for (int i = 2; i <= 1000; i++) {
                boolean isPrime = true;

                for (int j = 2; j < i; j++) {
                    if (i % j == 0) {
                        isPrime = false;
                        break;
                    }
                }

                if (isPrime) {
                    System.out.println(i + " - Name: " + Thread.currentThread().getName());
                }
            }
        } catch (Exception e) {
            System.out.println("Lỗi khi đang in số nguyên tố!");
        }
    }
}
