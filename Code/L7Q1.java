import java.util.*;
public class L7Q1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size:");
        int n=sc.nextInt();
        System.out.println("Enter the values:");
        int arr[]=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        int sum=0;
        double av=0;
        for(int i=0;i<n;i++)
        {
            sum+=arr[i];
        }
        av=sum/n;
        System.out.println("sum value are: "+sum);
        System.out.println("average value is: "+av);
    }
}
