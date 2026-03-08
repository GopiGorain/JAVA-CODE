package assignment1;

public class Q6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {1,3,5,3,9,1,30};
		int n=arr.length;
		outerloop:
		for(int i=0;i<n;i++)
		{
			for(int j=0;j<n;j++)
			{
				if(arr[i]==arr[j])
				{
					System.out.println("found : "+arr[i]);
					break outerloop;
				}
				
			}
		}
	}

}
