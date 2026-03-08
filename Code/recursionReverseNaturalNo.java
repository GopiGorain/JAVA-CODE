public class recursionReverseNaturalNo
{
    public static void revNaturalNo(int n)
    {
        if(n==0)
        {
            return;
        }
        System.out.println(n);
        revNaturalNo(n-1);
        System.out.println(n);
    }
    public static void main(String[] args) {
        int n=10;
        revNaturalNo(n);
    }
}