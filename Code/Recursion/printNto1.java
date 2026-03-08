package Recursion;

import java.util.Scanner;

public class printNto1 {
    public static void printN(int n,int i)
    {
        if(n==0)
        {
            return;
        }
        System.out.print(n + " ");
        printN(n-1,1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        printN(n,1);
    }
}