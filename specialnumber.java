import java.util.*;
public class specialnumber {
    public static void main(String[] args) {
        System.out.println("Enter the  special number:");
        int sum;int product;int num;
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
         
        int b=a/10;
        int c=a%10;
        sum= b + c;
        product= b * c;
        num=sum+product;
        
        if (a==num) {
            System.out.println("special number");
        } else {
            System.out.println("non special number");
        }
        
    }
}
