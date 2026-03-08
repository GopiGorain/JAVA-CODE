package assignment2;

import java.util.Scanner;

public class Recur3 {
	static int fiboN(int n)
	{
		if(n==0)
		{
			return 0;
		}
		if(n==1)
		{
			return 1;
		}
		return fiboN(n-1)+fiboN(n-2);
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Number: ");
		int n=sc.nextInt();
		int ans=fiboN(n);
		System.out.println(ans);
	}

}
