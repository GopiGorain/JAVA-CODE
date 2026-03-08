public class practiceSelectionSort {
    public static void selectionSort(int[]arr,int n)
    {
        for(int i=0;i<n;i++)
        {
            int min=i;
            for(int j=i+1;j<n;j++)
            {
                if(arr[min]>arr[j])
                {
                    min=j;
                }
            }
            int temp=arr[min];
            arr[min]=arr[i];
            arr[i]=temp;
        }
        for(int i=0;i<n;i++)
       System.out.print(arr[i] +" ");
    }
    public static void main(String[] args) {
        int arr[]={9,5,2,8,3,1,7};
        int n=arr.length;
        selectionSort(arr,n);
    }
}
