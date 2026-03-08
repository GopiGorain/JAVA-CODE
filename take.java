import java.util.*;

public class take {
    public static void main(String[] args) {
       //input
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter the name");
       String name=sc.nextLine();
       System.out.println(name);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int sum=a+b;
        System.out.println(sum);
        sc.close();
    }
}
