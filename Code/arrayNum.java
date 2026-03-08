public class arrayNum 
{
    public static void main(String[] args) 
    {   
      
    //   int[] arr = {1,2,0,0,0,0,3,4,5,6,3,4,5,2,3,7,4,2,5,3,4};
    //   int num=123;
    //   int carry=0;
    //   int n=arr.length;
    //   int number=0;
    //   int[] ans=new int[n+1];
    // //int ans=0;
    //     //int result= 0; // Use long to avoid overflow
    //     for (int i=0;i<arr.length;i++) 
    //     {
            
    //         number = arr[n-i-1]*num+carry;
    //         if(n>0)
    //         {
    //         carry=number / 10;
    //         ans[n-i]=number%10;
    //         }
    //         if(i==n-1 && carry>0)
    //         ans[0]=carry;
            
    //     }
    //     for (int ch : ans) 
    //     {
    //         System.out.print(ch + " ");
    //     }
    int n=5;
    for(int i=1;i<n;i++)
    {
        for(int j=n-i;j>0;j--)
        {
            System.out.print(" ");
        }
        for(int j=1;j<i+1;j++)
        {
            System.out.print("*"); 
        }
        for(int j=1;j<n;j++)
        {
            System.out.print("*");
        }
        // for(int j=1;j<i+1;j++)
        // {
        //     System.out.print("*");
        // }
        System.out.println();
    }
     
       
    }
}
