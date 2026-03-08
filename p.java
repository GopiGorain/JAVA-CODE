public class p 
{
    public static void main(String[] args) 
    {
        


  static void insert(int arr[],int i)
  {
       // Your code here
       for(int k=0;k<i;++k)
       {
           System.out.println(k+" ");
       }
  }
  //Function to sort the array using insertion sort algorithm.
  public void insertionSort(int arr[], int n)
  {
      //code here
     for (int i = 1; i < n; ++i) {
        int key = arr[i];
        int j = i - 1;
        while (j >= 0 && arr[j] > key) {
            arr[j + 1] = arr[j];
            j = j - 1;
        }
        arr[j + 1] = key;
    }
    
  
        
  
}
    }
    
}
