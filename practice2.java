import java.util.*;
public class practice2 {
    public static void main(String[] args) {
        
        int num=Integer.parseInt(args[0]);
        int num1=Integer.parseInt(args[1]);
        int num2=Integer.parseInt(args[2]);

        if(num==num1 && num1==num2)
        {
            System.out.println("Equal");
        }else{
            System.out.println("Not Equal");
        }
    }
}
