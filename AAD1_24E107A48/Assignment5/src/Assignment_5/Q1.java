package Assignment_5;

public class Q1 {

	public static void main(String[] args) {
		boolean flag=true;
		int arr[]= {1,3,2,7,4,6,5,8};
		int n=arr.length;
		
		for(int i=0;i<n/2;i++)
		{
			if(arr[i]>arr[(2*i)+1] && arr[i] >arr[(2*i)+2])
			{
				flag=false;
			}
		}
		System.out.println(flag);
		
	}

}
