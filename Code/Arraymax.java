import java.util.Arrays;

public class Arraymax {
    public static void main(String[] args) {
        int[] arr={1,33,4,5,3,5,11};
        int n=arr.length;
       // int n=arr.length;
        int max=arr[0];
        int min=arr[0];
       
        // int max = Arrays.stream(arr).max().getAsInt();
        // System.out.println(max);
        for (int i = 0; i < n; i++) 
        {
            max = Math.max(max, arr[i]);
            //min = Math.min(min, arr[i]);
        }
        int smax=arr[0];
        for (int i = 0; i < n; i++) 
        {
        if(arr[i]>smax  && arr[i]!=max)
            {
                smax=arr[i];
            }  
        }
        System.out.println(smax +" "+ max);
    }
}
