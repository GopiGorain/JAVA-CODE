import java.util.Scanner;
public class sinFunction {
 // Method to calculate factorial
 public static double factorial(int n) {
 double fact = 1;
 for (int i = 1; i <= n; i++) {
 fact *= i;
 }
 return fact;
 }
 // Method to calculate sin(x) using infinite series expansion
 public static double sinX(double x) {
 double sum = 0.0;
 double term;
 int n = 0;
 // Loop until the term is less than the acceptable error (10^-6)
 do {
 // Calculate the current term
 term = Math.pow(-1, n) * Math.pow(x, 2 * n + 1) / factorial(2 * n + 1);
 sum += term;
 n++;
 } while (Math.abs(term) >= 1e-6); // Check if the term is smaller than the acceptable error
 return sum;
 }
 public static void main(String[] args) {
 Scanner scanner = new Scanner(System.in);
 // Input value of x (in radians)
 System.out.print("Enter the value of x (in radians): ");
 double x = scanner.nextDouble();
 // Calculate sin(x)
 double result = sinX(x);
 // Display the result
 System.out.println("sin(" + x + ") = " + result);
 scanner.close();
 }
}




















