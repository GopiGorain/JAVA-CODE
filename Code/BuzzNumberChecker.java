import java.util.Scanner;

public class BuzzNumberChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num = sc.nextInt();

        // Compute remainder when divided by 7
        int divisibleBy7 = num % 7;

        // Compute the last digit of the number
        int endsWith7 = num % 10;

        // Result (1 means buzz number, 0 means not a buzz number)
        int Buzz = (1 - Math.min(1, divisibleBy7)) + Math.min(1, endsWith7 / 7);

        // Print result
        System.out.println(num+" is Buzz Number: " + (Buzz == 1));
    }
}
