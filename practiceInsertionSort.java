public class practiceInsertionSort {
    public static void insertionSort(int[] arr,int n)
    {
        for(int i=0;i<n;i++)
        {
            //int pos=i;
            int j=i;
            while(j>0 && arr[j-1]>arr[j])
            {
                
                    int temp=arr[j-1];
                    arr[j-1]=arr[j];
                    arr[j]=temp;
                
                j--;
            }
        }
       for(int i=0;i<n;i++)
       System.out.print(arr[i] +" ");
    }
    public static void main(String[] args) {
        int arr[]={9,5,2,8,3,1,7};
        int n=arr.length;
        insertionSort(arr,n);
    }
}
