import java.util.*;
public class multiple {
    public static void main(String[] args) {
        System.out.println("enter the number you want the multiple of --");
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();

        for(int i=1;i<11;i++){
            System.out.println(i*n);
        }
    }
    
}
