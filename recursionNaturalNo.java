public class recursionNaturalNo 
{
    public static void natural(int n)
    {
        if(n==11)
        {
            return;
        }
        System.out.println(n);
        natural(n+1);

    }
    public static void main(String[] args) 
    {
        int n=1; 
        natural(n);
    }
}
