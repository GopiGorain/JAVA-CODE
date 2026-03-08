package assignment2;

import java.util.Scanner;

public class Q2 {

    // Recursive method to convert decimal to hexadecimal
    public static void decimalToHex(int decimal) {
        if (decimal == 0) {
            return;
        }

        decimalToHex(decimal / 16);

        int remainder = decimal % 16;
        if (remainder < 10) {
            System.out.print(remainder);
        } else {
            System.out.print((char) ('A' + (remainder - 10)));
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a decimal number: ");
        int decimal = scanner.nextInt();

        if (decimal == 0) {
            System.out.println("Hexadecimal: 0");
        } else {
            System.out.print("Hexadecimal: ");
            decimalToHex(decimal);
            System.out.println();
        }

        scanner.close();
    }
}

