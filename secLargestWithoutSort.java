public class secLargestWithoutSort
{
    public static void main(String[] args)
    {
        int[] arr={2,4,8,4,76,7,8};
        int largest=arr[0];
        for(int i=0;i<arr.length;i++)
        {
         if(arr[i] > largest)
         {
            largest=arr[i];
         }
        } 
        int sec_largest=arr[0];
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i] > sec_largest && arr[i] != largest)
            {
                sec_largest=arr[i];
            }
        }
        System.out.println(sec_largest);
    }
}
