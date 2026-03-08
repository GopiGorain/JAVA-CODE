//Write a function that takes a positive integer and returns the number of digits.


import java.util.*;
public class B5 
{
    public static void numDigits(int n)
    {
        int c=0;
        while(n>0)
        {
            n=n/10;
            c++;
        }
        System.out.println("No. of digits :"+c);
    }
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();

        numDigits(n);
    }
}
