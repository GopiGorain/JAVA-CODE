public class frequency 
{
    public static void main(String[] args
    {
        int arr[]={1,2,2,1,4,2,3,6,7,7,6};
        int n=arr.length;
        int max=arr[0];
        for(int i=0;i<n;i++)
        {
            if(arr[i]>max)
            max=arr[i];
        }
        int arr1[]=new int[max+1];
        for(int i=0;i<n;i++)
        {
            arr1[arr[i]]++;
        }
        System.out.println(arr1);
    }
}
