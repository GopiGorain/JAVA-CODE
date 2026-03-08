public class sumOfDigit 
{
    public static void main(String[] args) 
    {
        int n=772456;
        int sum=0;
       // int temp=n;
        while(n!=0)
        {
           int p= n%10;
            sum+=p;
            n/=10;
        }
        System.out.println(sum);
    }
}
