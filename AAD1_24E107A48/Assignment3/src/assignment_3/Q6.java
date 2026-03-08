package assignment_3;

public class Q6 {

	public static void main(String[] args) {
	int arr[]= {2,2,4,5,6,5,7};
	int n=arr.length;
	for(int i=0;i<n;i++)
	{
		for(int j=i+1;j<n;j++)
		{
			if(arr[i]==arr[j])
			{
				System.out.print(arr[i] +" ");
			}
		}
	}

	}

}
