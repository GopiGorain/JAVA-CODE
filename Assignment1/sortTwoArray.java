package Assignment1;

// Online Java Compiler
// Use this editor to write, compile and run your Java code online

class sortTwoArray {
    public static void bubblesort(int[] arr,int n1)
    {
       // int n=arr.length;
        for(int i=0;i<n1;i++)
        {
            for(int j=0;j<n1-i-1;j++)
            {
                if(arr[j+1]<arr[j])
                {
                    int temp=arr[j+1];
                    arr[j+1]=arr[j];
                    arr[j]=temp;
                }
            }
        }
    }
    public static void printv(int[] arr,int n)
        {
            
            for(int i=0;i<n;i++)
            {
                System.out.print(arr[i] + " ");
            }
        }
    public static void main(String[] args) {
       int A[]={5,7,11,19,23};
       int n1=A.length;
       int B[]={6,13,20};
       int n2=B.length;
       int C[]=new int[n1+n2];
       int n3=C.length;
      // System.out.print);
      bubblesort(A,n1);
      bubblesort(B,n2);
    //   printv(A,n1);
    //   printv(B,n2);
      for(int i=0;i<n1;i++)
      {
          C[i]=A[i];
      }
        int j=n1;
       for(int i=0;i<n2;i++)
      {
          C[n1++]=B[i];
      }
     // printv(C,n3);
      bubblesort(C,n3);
      printv(C,n3);
    }
}
