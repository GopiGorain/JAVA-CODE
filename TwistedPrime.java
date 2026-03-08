import java.util.*;
public class TwistedPrime {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number : ");
        int n=sc.nextInt();
        int temp=n;
        int rem=0,c=0,num=0;
        while(n>0)
        {
            rem=n%10;
            num=num*10+rem;
            n/=10;

        }
        for(int i=1;i<=temp/2;i++)
        {
            if(temp%i==0)
            {
                c++;
            }
        }
        if(temp==num && c==1)
        {
            System.out.println("TwistedPrime");
        }else{
            System.out.println("not TwistedPrime");
        }
        sc.close();
    }
}
