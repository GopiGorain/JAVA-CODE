package assignment_3;

import java.util.Arrays;

public class Q10 {

	public static void main(String[] args) {
//		int []A= {1,2,3,1,1,4,5,6,5};
//		int n=A.length;
		
		int arr[]= {1,2,3,1,1,4,5,6,5};
		int n=arr.length;
		int c1=0,temp=0;
		Arrays.sort(arr);
		for(int i=0;i<n-1;i++)
		{
			if(arr[i] != arr[i+1])
			{
				temp+=arr[i];
			}
		}
		//System.out.println(21);
		System.out.println(temp);
	}

}
