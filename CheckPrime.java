import java.util.Scanner;

public class CheckPrime {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PrimeHelper helper = new PrimeHelper();

        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        if (helper.isPrime(number)) {
            System.out.println(number + " is a prime number.");
        } else {
            System.out.println(number + " is not a prime number.");
        }

        scanner.close();
    }
}
