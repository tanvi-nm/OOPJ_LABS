// Write a program in Java to print all 3-digit prime numbers.[C]

public class Program8 {
    public static void main(String[] args) {

        System.out.println("3 digit prime numbers: ");
        for (int i = 100; i < 1000; i++) {
            boolean isPrime = true;
            for (int j = 2; j * j <= i; j++) {
                if (i % j == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (isPrime) {
                System.out.print(i + ", ");
            }
        }
    }
}
