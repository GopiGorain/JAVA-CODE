import java.util.*;
public class circumraidus 
{
    public static  void circumRadius(double r)
    {
        double cir =(2*3.14*r);
        {
        System.out.println(cir);
        }
    }
    public static void main(String[] args)
    {
        double cir=0;
        Scanner sc= new Scanner(System.in);
        double r=sc.nextInt();

        circumRadius(r);
    }
}
