import java.util.*;
public class checkcondi {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter  no 2times");
        int a=sc.nextInt();
        int b=sc.nextInt();
        
        if (a==b) {
            System.out.println("same");
        } else
        if (a>b) {
            System.out.println("a is greater");
        }else
        if(a<b) {
            System.out.println("a is different");
            }    
    }
}
