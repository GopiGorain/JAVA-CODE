public class FibonacciOptimized {
    public static void main(String[] args) {
        int n = 10; // Example: Find the 10th Fibonacci number
        System.out.println("The " + n + "th Fibonacci number is: " + fibonacci(n));
    }

    public static int fibonacci(int n) {
        if (n <= 1) {
            return n; // Base cases: F(0) = 0, F(1) = 1
        }

        int prev2 = 0; // F(0)
        System.out.print(prev2 +" ");
        int prev1 = 1; // F(1)
        System.out.print(prev1 +" ");
        int current = 0; 

        for (int i = 2; i <= n; i++) {
            current = prev1 + prev2; // F(i) = F(i-1) + F(i-2)
            prev2 = prev1;
            //System.out.print(prev2 +" " );          // Update prev2 to F(i-1)
            prev1 = current;        // Update prev1 to F(i)
            System.out.print(prev1 +" ");
        }
        System.out.println();

        return current; // F(n)
    }
}

