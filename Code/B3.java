// Write a Python function to add the squares of the even numbers between 1 and 50 (both included)

//import java.math.*;
public class B3 
{
    public static void power(int a,int b)
    {
        double sum=0;
        for(int i=a;i<=b;i++)
        {
            if(i%2==0)
            {
                int p=i*i;
                sum+=p;
                //System.out.println(sum);
            }
        }
        System.out.println(sum);
    }
    public static void main(String[] args) 
    {
        int a=1;
        int b=50;
        power(a,b);

    }
}
