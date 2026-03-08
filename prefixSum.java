public class prefixSum {
    // public static void preSum(int[] arr) {
    //     int n=arr.length;
    //     int arr1[]=new int[n];
    //     int sum=0;
    //     for(int i=2;i<n-1;i++)
    //     {
    //         sum+=arr[i];
    //         arr1[i]=sum;
    //     }
        
    //}
    public static void main(String[] args) {
        int arr[]={1,4,2,3,4};
        //preSum(arr);
        int n=arr.length;
        int arr1[]=new int[n];
        int sum=arr[0];
        arr1[0]=sum;
        for(int i=1;i<n;i++)
        {
            sum+=arr[i];
            arr1[i]=sum;
        }
        for(int i=0;i<n;i++)
        {
        System.out.print((arr1[i]+ " "));
        }
    }
}
