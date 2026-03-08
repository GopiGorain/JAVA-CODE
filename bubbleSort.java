public class bubbleSort 
{
    public static void main(String[] args)
    {
        //int[] arr={2,5,4,7,5,6,5,9,8};
        int[]   arr = {1, 2, 3, /* ... */ 99998, 99999}; // Initialize with specific values

        int temp;
        for(int i=0;i<arr.length;i++)
        {
            for(int j=i+1; j<arr.length;j++)
            {
                if(arr[i]>arr[j])
                {
                    temp=arr[i]; 
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
            }  
        }        
        for (int i : arr)
        {
            System.out.print(i + " ");
        }
    }
}
