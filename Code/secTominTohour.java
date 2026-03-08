import java.util.*;
public class secTominTohour {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        //int s=sc.nextInt();
    //    changing from second
        // int hour=(s/(60*60));
        // System.out.println(hour);
        // int min=(s/60);
        // System.out.println(min);
        // int year =(s/84600);
        // System.out.println(year);

        //changing from minute

        int min=sc.nextInt();
        int days=(min/(60*24));
        int year =(min/(60*24*30*12));
        System.out.println("day = "+days +" year="+year);

    }
}
