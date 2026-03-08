import java.util.*;
public class findMiddleElement {
    public static String middle(String str)
    {
        int n=str.length();
        int i=0;
        int p=((n+i)/2);
        return str.valueOf(str.charAt(p));
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number: ");
        String str=sc.nextLine();

       System.out.println( middle(str));

    }
}
