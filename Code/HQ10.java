import java.util.*;
public class HQ10 {
    public static void main(String[] args) {
        int a=0,b=1,c=1;
        int sum=0, temp;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number >3 :");
        int n=sc.nextInt();
        for(int i=3;i<=n;i++)
        {
            sum=a+b+c;
             temp=sum;
             a=b;
             b=c;
             c=temp;
             

        }
        System.out.println(sum);
    }
}
