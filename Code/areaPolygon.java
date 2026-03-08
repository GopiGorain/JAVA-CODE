import java.util.Scanner;

public class areaPolygon {
    public static double area(int n,double side)
    {
        return ((n*side*side)/(4*Math.tan(Math.PI/n)));
    }
    
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the number of side: ");
        int n=sc.nextInt();
        System.out.println("Enter the number the number of side:");
        double side =sc.nextDouble();
        System.out.println(area(n,side));
    }
}
