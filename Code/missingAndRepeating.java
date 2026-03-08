import java.util.ArrayList;

public class missingAndRepeating {
    
    // Function to find two elements in array
    ArrayList<Integer> findTwoElement(int arr[]) {
        // code here
        int max=arr[0];
        int n=arr.length;
        int sum=0;
        int sum2=0;
        int mis=-1;
        int p=0;
        ArrayList<Integer> list=new ArrayList<>();
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                if(arr[i]==arr[j])
                {
                    p=arr[i];
                    list.add(p);
                }
            }
            if(max<arr[i])
            {
                max=arr[i];
            }
            sum+=arr[i];
        }
         for(int i=1;i<=max;i++)
         {
             sum2=sum2+i;
         }
         sum=sum-p;
         mis=sum2-sum-1;
         list.add(mis);
         return list;
    }
    public static void main(String[] args) {
        int[] arr={2,2};
        findTwoElement(arr);
       
    }
}


