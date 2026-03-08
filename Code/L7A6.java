public class L7A6 {
    
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5};
        int arr1[]=new int[5];
        int n=arr.length;
        int i=0;
        int j=n-1;
       while(i<n && j>=0)
       {
           arr1[i]=arr[j];
           i++;
           j--;
       }
       for (int j2 = 0; j2 < arr1.length; j2++) {
        System.out.print(arr1[j2] +" ");
       }


       
    }
}
