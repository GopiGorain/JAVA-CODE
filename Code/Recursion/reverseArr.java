package Recursion;

public class reverseArr {
    public static void reverse(int arr[],int i,int n)
    {
        
        
        if( i>=n/2)
            return;
        int temp=arr[i];
        arr[i]=arr[n-1];
        arr[n-1]=temp;
        
        reverse(arr,i+1,n-1);
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5};
        int i=0;
        int n=arr.length;
        reverse(arr,i,n);
        for(var ele:arr) System.out.print(ele+" ");
    }
}
