// Find the numbers between 100 and 500, which are divisible by 3 and multiples of 5 using function in
// Python.


public class B2 
{
    public static void mul(int a,int b)
    {
        for(int i=a;i<b;i++)
        {
            if(i%3==0 && i%5==0)
            {
                System.out.println(i);
            }
        }
    }
    public static void main(String[] args) 
    {
        int a=100;
        int b=500;
        mul(a,b);
        
    }
}
