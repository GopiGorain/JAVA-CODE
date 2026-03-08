package Recursion;

public class meanOfArray {
    public static int meanA(int arr[])
    {
        int n=arr.length;
        int i=0,sum=0;
        if(n==i)
        {
            return sum;
        }
        while(i<n)
        {
            sum+=arr[i];
            i++;
        }
        return sum/n;
    }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6,7,8};
        int ans=meanA(arr);
        System.out.println(ans);
    }
}
