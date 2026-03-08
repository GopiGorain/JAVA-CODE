package assignment1;

import java.util.Scanner;

public class Q4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
//		System.out.println("Enter the number : ");
//		int n=sc.nextInt();
		int arr[]= {1,3,37,2,4,3,6,3,6};
		System.out.println("Enter the number you want to search : ");
		int key=sc.nextInt();
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]==key)
			{
				System.out.println("Found at : "+i);
			}
		}
	}

}
