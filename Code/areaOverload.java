import java.util.Scanner;

public class areaOverload 
{
    public static double area(int b,int h)
    {
        double area=1/2.0*b*h;
        return area;
    }

    public static int area(int b)
    {
        return b*b*b;
    }
    public static double area(float r)
    {
        return Math.PI*r*r;
    }
    public static double area(double l ,int b)
    {
        return l*b;
    }
    public static void main(String[] args) 
    
    {
        Scanner sc=new Scanner(System.in);
        // System.out.println("Enter the values:");
        System.out.println(area(4, 30));
        System.out.println( area(3));
        System.out.println(area(5));
        System.out.println(area(5, 8));

    }

}