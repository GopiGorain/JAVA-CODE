package Assignment_4;

public class Q5 {

	public static void main(String[] args) {
		 int arr[]= {1,2,3,4,5};
		 int n=arr.length,sum1=0,c=0;
//		 for(int i=0;i<n;i++)
//			{
//				sum1+=arr[i];
//			}
		 for(int i=0;i<n;i++)
			{
			 	int sum=0;
				for(int j=i+1;j<n;j++)
				{
					sum=arr[i]+arr[j];
					for(int k=j+1;k<n;k++)
					{
						if(sum>arr[k])
						{
							c++;
						}
					}
				}                                                                              
			}
		 System.out.println(c);

	}

}
