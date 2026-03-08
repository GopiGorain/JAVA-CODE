import java.util.*;

public class takeinput2 {
    public static void main(String[] args) {
       //input
       System.out.println("enter name -");
       Scanner sc = new Scanner(System.in);
       String name=sc.nextLine();
       System.out.println("your name is -");
       System.out.println(name);
        // int a=sc.nextInt();
        // int b=sc.nextInt();
        // int sum=a+b;
        // System.out.println(sum);
        sc.close();
    }
}
