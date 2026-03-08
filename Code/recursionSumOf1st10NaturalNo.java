public class recursionSumOf1st10NaturalNo
{
    public static void sumOfNo(int i,int n,int sum)
    {
        if(i==n)
        {
            sum+=i;
            System.out.println(sum);
            return;
        }
        sum+=i;
        sumOfNo(i+1,n,sum);

    }
    public static void main(String[] args) 
    {
        //int i=1,n=5,sum=0;
        sumOfNo(1,5,0 );
    }
}