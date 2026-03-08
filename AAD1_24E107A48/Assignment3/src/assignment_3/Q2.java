package assignment_3;

public class Q2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {5,1,1,1,2,3,5};
		int n=arr.length;
		int sum=Integer.MAX_VALUE;
		while (sum!=0)
		{
			sum=0;
			for(int i=0;i<n;i++)
			{
				if(arr[i]!=0)
				{
					arr[i]--;
				}
			}
			for(int i=0;i<n;i++)
			{
				if(arr[i]!=0)
					System.out.print(arr[i]+" ");
				sum=sum+arr[i];	
			}
			if(sum==0)
			{
				System.out.println("0");
			}
			System.out.println();
		}
		
		
		
	}

}
