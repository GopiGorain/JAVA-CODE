public class selectionSort 
{
    public static void smallest(int arr[] )
    {
        for(int i=0;i<arr.length;i++)
        System.out.print(arr[i]+" ");
        System.out.println();
    }
    public static void main(String[] args) 
    {
        int[] arr={4,43,5,7,6,35,9,8,1};
        //int small=arr[0];
        for(int i=0;i<arr.length-1;i++)
        {
            int small=i;
            for(int j=i+1;j<arr.length;j++)
            {
                if(arr[small]>arr[j])
                {
                    small=j;
                }
            }
            int temp= arr[small];
            arr[small]=arr[i];
            arr[i]=temp;
            //System.out.println(arr[i]);
        }

        smallest(arr);
    }
}
