public class NestedIfExample {
    public static void main(String[] args) {
        int number = 24;

        if (number % 2 == 0) {
            // The number is even
            System.out.print("Even ");
            if (number % 6 == 0) {
                System.out.println("and divisible by 6.");
            } else {
                System.out.println("but not divisible by 6.");
            }
        } else {
            // The number is odd
            System.out.print("Odd ");
            if (number % 3 == 0) {
                System.out.println("and divisible by 3.");
            } else {
                System.out.println("but not divisible by 3.");
            }
        }
    }
}

