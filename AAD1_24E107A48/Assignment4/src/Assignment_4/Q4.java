package Assignment_4;

public class Q4 {

	public static void main(String[] args) {
		int arr[]= {4,8,1,2,16,15};
		int n=arr.length;
		int sum=0,sum1=0;
		for(int i=0;i<n;i++)
		{
			sum1+=arr[i];
		}
		for(int i=0;i<n;i++)
		{
			for(int j=i+1;j<n;j++)
			{
					sum=arr[i]+arr[j];
					int restsum=sum1-sum;
					if (sum==restsum)
					{
						System.out.println(arr[i]+" "+arr[j]);
					}
			}
			
		}

	}

}
