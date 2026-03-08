package assignment1;

import java.util.Arrays;

public class Q5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {1,3,37,2,4,3,6,3,6};
		int key=4;
		int start=0;
		int end=arr.length-1;
		Arrays.sort(arr);
		while(start<=end)
		{
			int mid =start+(end-start)/2;
			if(mid==key)
			{
				System.out.println("Found at index : "+mid);
			}
			if(mid<key)
			{
				start=mid+1;
			}else
			{
				end=mid-1;
			}
		}
	}

}
