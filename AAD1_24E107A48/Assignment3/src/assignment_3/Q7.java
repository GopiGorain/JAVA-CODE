package assignment_3;

import java.util.Scanner;

public class Q7 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number of element: ");
		int n=sc.nextInt();
		int num=(n*(n+1))/2;
		int arr[]=new int[n];
		System.out.println("Enter the value: ");
		for(int i=0;i<n-1;i++)
		{
			arr[i]=sc.nextInt();
		}
		int sum=0;
		for(int i=0;i<n;i++)
		{
			sum+=arr[i];
		}
		
		System.out.println("missing number is :"+(num-sum));
	}

	
}
