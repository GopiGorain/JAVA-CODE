public class bit 
{
    public static void main(String[] args) 
    {
        int n=5;
        int pos=2;
        int bitmark=1<<pos;

        if((bitmark & n)==0)
        {
            System.out.println("Bit was zero");
        }
        else
        {
            System.out.println("Bit was one");
        }
    }
}
