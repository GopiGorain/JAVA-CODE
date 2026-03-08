public class subarray 
{
    
    public static int SumA(int arr[],int n, int target) 
    {
        
        int j=0;
        int sum=0;
        for(int i=0;i<n;i++)
        {
            sum+=arr[i];
            while( sum>target)
            {
                sum-=arr[j];
                j++;
            }
            if(sum==target)
            {
                return 1;
            }
        }
        return 0;

    }

    public static void main(String[] args) 
    {
        int arr[]={1,2,3,4,5};
        int n=arr.length;
        
        int target=11;
        
        System.out.println(SumA(arr,n,target));  
    }

}
