package assignment_3;

public class Q1 {

	public static void main(String[] args) {
		int arr[]= {1,6,2,65,3,8,3};
		int n=arr.length;
		
		
		for(int i=0;i<n;i++)
		{
			int max=i;
			for(int j=i+1;j<n;j++)
			{
				if(arr[j]<arr[max])
				{
					max=j;
				}
			}
			int temp=arr[i];
			arr[i]=arr[max];
			arr[max]=temp;
		}
		for(int i=0;i<n;i++)
		{
			System.out.print(arr[i]+" ");
		}
	}

}
