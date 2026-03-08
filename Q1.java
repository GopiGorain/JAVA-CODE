import java.util.Scanner;
public class Q1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter 1st the number : ");
		int n=sc.nextInt();
		System.out.println("Enter 2nd the number : ");
		int p=sc.nextInt();
		int sum=0;int sum1=0;
		for(int i=1;i<n;i++)
		{
			if(n%i==0)
			{
				sum+=i;
			}
		}
		for(int i=1;i<n;i++)
		{
			if(p%i==0)
			{
				sum1+=i;
			}
		}
		if(sum==p && sum1==n)
		{
			System.out.println(n+" and "+p+" are amicable number");
		}
		else
		{
			System.out.println(n+" and "+p+" are not amicable number");
		}
	}

}
