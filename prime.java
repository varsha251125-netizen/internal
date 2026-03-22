import java.util.Scanner;

public class PrimeNumberChecker {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number to check: ");
        int num = scanner.nextInt();
        scanner.close();

        if (isPrime(num)) {
            System.out.println(num + " is a prime number.");
        } else {
            System.out.println(num + " is not a prime number.");
        }
    }

    /**
     * Checks if a given integer is a prime number.
     * A prime number is a natural number greater than 1 that has no positive divisors other than 1 and itself.
     *
     * @param number The number to check for primality.
     * @return true if the number is prime, false otherwise.
     */
    public static boolean isPrime(int number) {
        // Numbers less than 2 are not prime
        if (number <= 1) {
            return false;
        }

        // Check for factors from 2 up to the square root of the number
        for (int i = 2; i * i <= number; i++) {
            if (number % i == 0) {
                // If a factor is found, it's not a prime number
                return false;
            }
        }

        // If no factors were found in the loop, the number is prime
        return true;
    }
}
