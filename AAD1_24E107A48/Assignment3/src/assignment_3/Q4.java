package assignment_3;

public class Q4 {

	public static void main(String[] args) {
		int arr[]= {1,2,6,5,4,7};
		int n=arr.length;
		int p=0,k=0;
		for(int i=0;i<n-1;i++)
		{
			if(arr[i+1]>arr[i]) {
				p=i;
				for(int j=i;j<n-1;j++)
				{
					if(arr[j+1]>arr[j])
					{
						k=j;
					}
				}
			}
		}
		for(int j=p;j<=k/2;j++)
		{
			int temp=arr[p];
			arr[p]=arr[k];
			arr[k]=temp;
		}
		for(int num:arr)
		{
			System.out.print(num+" Abhi code galat hai sorted nhi aaya hai ruk jao....");
		}
	}

}
