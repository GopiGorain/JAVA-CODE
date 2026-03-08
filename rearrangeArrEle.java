public class rearrangeArrEle {

    public static void rearrangeArray(int[] arr,int n)
    {
        int[] pos=new int[n/2];
        // int[] neg=new int[n/2];
         int j=0,k=0;
        // for(int i=0;i<n;i++)
        // {
        //     if(arr[i]<0)
        //     {
        //         neg[j++]=arr[i];
        //     }
        //     else{
        //         pos[k++]=arr[i];
        //     }
        // }
        // j=0;k=0;
        // for(int i=0;i<n/2;i++)
        // {
        //     //if(i%2==0)
        //     {
        //         arr[i*2]=pos[j++];
        //   //  }else{
        //         arr[i*2+1]=neg[k++];
        //     }

        // }
        for(int i=0;i<n;i++)
        {
            if(arr[i]%2==0)
            {
                pos[i*2]=arr[i];
            }else{
                pos[i*2+1]=arr[i];
            }
        }
        
        for (int b : arr) {
            System.out.print(b +" ");
        }
    }
    public static void main(String[] args) 
    {
        int arr[]={-1,2,-3,4,-5,-6,7,8};
        int n=arr.length;
        rearrangeArray(arr, n);
    }
}
