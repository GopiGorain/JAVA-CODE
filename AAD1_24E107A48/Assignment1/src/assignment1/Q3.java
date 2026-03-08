package assignment1;
import java.util.*;
public class Q3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number : ");
		int n=sc.nextInt();
		int a=0,b=1,sum=0;
		//System.out.print(a+" "+b+" ");
		for(int i=0;i<n;i++)
		{
			sum=a+b;
			//System.out.print(sum+" ");
			a=b;
			b=sum;
		}
		System.out.print(sum);
	}

}
