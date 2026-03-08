import java.util.Scanner;
public class L7A5 {
    
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the size: ");
        int n=sc.nextInt();

        int arr[]=new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]=sc.nextInt();
        } 
        int m=arr[0];
        for (int i = 0; i < n; i++) {
            if(arr[i]>m)
            {
                m=arr[i];
            }
        }
        //System.out.println(m);
        int p=arr[1];
        for (int i = 0; i < n; i++) {
            if(arr[i]>p && arr[i]!=m)
            {
                p=arr[i];
            }
        }

        System.out.println("Second largest number is :"+p);
         
    }
}
