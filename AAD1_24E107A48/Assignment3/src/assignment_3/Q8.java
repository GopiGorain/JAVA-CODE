package assignment_3;

public class Q8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {2,2,4,5,6,5,7};
		int n=arr.length;
		int max=arr[0],min=arr[0];
		for(int i=0;i<n;i++)
		{
			if(arr[i]>max)
			{
				max=arr[i];
			}
			if(arr[i]<min)
			{
				min=arr[i];
			}
		}
		int max1=arr[0],min1=arr[0];
		for(int i=0;i<n;i++)
		{
			if(arr[i]>max1 && max != max1 )
			{
				max=arr[i];
			}
			if(arr[i]<min && min != min1)
			{
				min=arr[i];
			}
		}
		System.out.println("difference of max is : "+(max-max1));
		System.out.println("difference of max is : "+(min-min1));
	}

}
