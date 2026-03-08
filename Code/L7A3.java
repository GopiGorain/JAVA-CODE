import java.util.*;
public class L7A3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Size:");
        //int n=sc.nextInt();

        int arr[]=new int[10];
        int n=arr.length;
        System.out.print("Enter the elements:");
        int p=0;
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            // p=p+1;
            // if(arr[i]==0) {
            //     break;
            // }
             //p=p+1;
        }
        System.out.println("Enter the number to be searched :");
        int k=sc.nextInt();

        for (int i = 0; i < arr.length; i++) {
            if(arr[i]==k)
            p++;
        }
        if(p>=1)
        System.out.println(k+" appers "+p+ " times");
        else
        System.out.println(k+" does not apper");
    }
}
