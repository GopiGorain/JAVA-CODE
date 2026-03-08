package assignment1;

public class Q7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {1,3,5,3,9,1,30};
		int n=arr.length;
		
		for(int i=0;i<n;i++)
		{
			for(int j=0;j<n;j++)
			{
				if(arr[i]==arr[j] && i!=j)
				System.out.print(arr[i]+" ");
			}
		}
	}

}
