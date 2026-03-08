package assignment2;

import java.util.Scanner;

public class Recur1 {
	public static int printSum(int n) {
		if(n==0)
		{
			return 0;
		}
		return n+printSum(n-1);
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the value: ");
		int n=sc.nextInt();
		int ans=printSum(n);
		System.out.println(ans);

	}

}
