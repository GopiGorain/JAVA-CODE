public class recursionFibonacci 
{
    public static void recursionfib(int a,int b,int sum,int n)
    {
        if(n==0)
        {
            return;
        }
        sum=a+b;
        a=b;
        b=sum;
        System.out.println(sum);
        sum=0;
        
        recursionfib(a,b,sum,n-1);
        
    }
    public static void main(String[] args) 
    {
        
        recursionfib(0,1,0,6);
    }
}
