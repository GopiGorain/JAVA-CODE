import java.util.*;
public class recursionFact
{
    public static void facOfNo(int i,int n,int fac)
    {
        if(i==n)
        {
            fac*=i;
            System.out.println(fac);
            return;
        }
        fac*=i;
        System.out.println(fac);
        facOfNo(i+1,n,fac);

    }
    public static void main(String[] args) 
    {
        //int i=1,n=5,fac=0;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter value of N:");
        int n=sc.nextInt();
        facOfNo(1,n,1 );
    }
}
