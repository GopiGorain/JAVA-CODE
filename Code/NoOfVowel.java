
import java.util.*;
public class NoOfVowel {
public static int additionSimple(int x,int y)
{
    return x+y;
}
public static int substractionSimple(int x,int y)
{
    return y-x;
}
public static int multiplicationSimple(int x,int y)
{
    return x*y;
}
public static double divisionSimple(int x,int y)
{
    if(y==0)
    {
        System.out.println("Error :zero can not divide zero.");
        return 0;
    }
    return x/y;
}
public static double remainderSimple(int n,int m)
{
    if(m==0)
    {
        System.out.println("Error:zero can not divide.");
        return 0.0;
    }
    return n%m;
}
public static double squareRoots(int n)
{
    return Math.sqrt(n);
}

    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.println(/*1.Addition
        2.Substraction
        3.Multiplication
        4.division
        5.remainder
        6.roots
        */);
        // System.out.println("Do you want to continue y/n:");
        //     int ch=sc.next().charAt(0);
        //     if(ch==('y')){
        int c=sc.nextInt();
        switch (c) {
            case 1:{
            System.out.println("Enter the number for x:");
            int x=sc.nextInt();
            System.out.println("Enter the number for y:");
            int y=sc.nextInt();
            System.out.println(additionSimple(x, y));
                break;
            }
            case 2:{
                System.out.println("Enter the number for x:");
                int x=sc.nextInt();
                System.out.println("Enter the number for y:");
                int y=sc.nextInt();
                System.out.println(substractionSimple(x, y));
                    break;
                }
                case 3:{
                    System.out.println("Enter the number for x:");
                    int x=sc.nextInt();
                    System.out.println("Enter the number for y:");
                    int y=sc.nextInt();
                    System.out.println(divisionSimple(x, y));
                        break;
                    }
                    case 4:{
                        System.out.println("Enter the number for n:");
                        int n=sc.nextInt();
                        System.out.println("Enter the number for m:");
                        int m=sc.nextInt();
                        System.out.println(remainderSimple(n, m));
                            break;
                        }
                        case 5:{
                            System.out.println("Enter the number for :");
                            int n=sc.nextInt();
                            System.out.println(squareRoots(n));
                                break;
                            }
                        }
       // }

    }
}
