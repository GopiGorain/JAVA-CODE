package assignment_3;

public class Q3 {

	public static void main(String[] args) {
		int arr1[]= {7,11,19,22};
		int arr2[]= {6,3,1,20};
		int arr[]=new int[arr1.length+arr2.length];
		int k=0;
		for(int i=0;i<arr1.length;i++)
		{
			arr[k++]=arr1[i];
		}
		for(int i=0;i<arr2.length;i++)
		{
			arr[k++]=arr2[i];
		}
		for(int i=0;i<arr.length;i++)
		{
			int max=i;
			for(int j=i+1;j<arr.length;j++)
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
		for(int i=0;i<arr.length;i++)
		{
			System.out.print(arr[i]+" ");
		}
	}

}
