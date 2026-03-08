package assignment2;

public class Recur4 {
	 static int linearSearch(int arr[],int n,int x)
	 {
		 if(n==0)
		 {
			 return -1;
		 }
		 if(arr[n-1]==x)
		 {
			 return n-1;
		 }
		 return linearSearch(arr,n-1,x);
	 }
	 
	public static void main(String[] args) {
		int arr[]= {1,2,3,4,5,6,7,8};
		int n=arr.length;
		int x=6;
		System.out.println(linearSearch(arr,n,x));
	}

}
