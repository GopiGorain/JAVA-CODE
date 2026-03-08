package assignment2;

public class binarySearch {
	static int binarySearch(int []arr,int start,int end,int x)
	{
		if(start>end)
		{
			return -1;
		}
		int mid=start+(end-start)/2;
		if(arr[mid]==x)
		{
			return mid;
		}
		else if(arr[mid]<x)
		{
			return binarySearch(arr,mid+1,end,x);
		}else {
			return binarySearch(arr,start,mid-1,x);
		}
	}
	public static void main(String[] args) {
		int arr[]= {1,2,3,4,5,6,7,8};
		int n=arr.length;
		int x=6;
		int start=0,end=n-1;
		
		System.out.println(binarySearch(arr,start,end,x));

	}

}
