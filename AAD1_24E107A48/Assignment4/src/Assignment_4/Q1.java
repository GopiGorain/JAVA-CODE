package Assignment_4;
import java.util.Scanner;

public class Q1 {

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter how many numbers");
	int n=sc.nextInt();
	int[] a=new int[n];
	System.out.println("Enter the elements of the array");
	for(int i=0;i<n;i++) {
		a[i]=sc.nextInt();
	}
	boolean ascending=true;
	boolean descending =true;
	for (int i=0;i<n-1;i++) {
		if (a[i]<a[i]+1) {
			descending =false;
		}
		else if (a[i]>a[i]+1) {
			ascending =false;
		}
	}
	if(ascending==true) {
		System.out.println("Yes ascending");
	}
	else if (descending==true) {
		System.out.println("Yes descending");
	}
	else {
		System.out.println("No");
	}
	
	

	}

}

