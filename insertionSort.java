public class insertionSort 
{
    public static void insertion(int arr[]) 
    {
        for(int i=1;i<arr.length;i++)
        {
            int current=arr[i];
            int j=i-1;
           
            while(j>=0 && current < arr[j])
            {
                arr[j+1]=arr[j];
                j--;
            }            
            
            arr[j+1]=current;  
        }
    }
    public static void main(String[] args) 
    {

        int[] arr={2,5,2,7,0,4,8,6};
        
        insertion(arr);

        for(int i=0;i<arr.length;i++)
        {
            System.out.print(arr[i] + " ");
        }
    }

}
