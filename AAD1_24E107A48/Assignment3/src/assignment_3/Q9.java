package assignment_3;

public class Q9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {2,2,4,5,6,5,7,2,5,5,6};
		int n=arr.length;
		int c1=0,temp=0;
		for(int i=0;i<n;i++)
		{
			int c=0;
			for(int j=0;j<n;j++)
			{
				if(arr[i]==arr[j] && i != j)
					c++;
			}
			if(c>c1)
			{
					c1=c;
				 temp=arr[i];
				// System.out.println(temp);
			}
		}
		System.out.println(temp);
	}

}
