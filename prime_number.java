import java.util.*;

public class prime_number {
    public static void main(String[] args) {
        System.out.print("Enter a number: ");
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        if (number == 2) {
            System.out.println("The number is prime.");
        } else {
            boolean isPrime = true;
            for (int i = 2; i < Math.sqrt(number); i++) {
                if (number % i == 0) {
                    isPrime = false;
                }
            }
            if (isPrime == true) {
                System.out.println("The number is prime.");
            } else {
                System.out.println("The number is not prime.");
            }
            sc.close();
        }

    }
}
