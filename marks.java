import java.util.*;
public class marks {
    public static void main(String[] args) {
    Scanner sc =new Scanner(System.in);
    int input;
        
    do{
        int i =sc.nextInt();
        if (i>=90 && i<=100) {
        System.out.println("This is good");
        } else if (i>=60 && i<=89){
            System.out.println("this is also good");
        }else if(i<=59 && i>=0){
            System.out.println("this is well");
        } else {
            System.out.println("invalid");
        }
        
        System.out.println("enter 1 or 0");
         input =sc.nextInt();
        
    }while(input==1);

    }
}