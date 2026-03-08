import java.util.*;
public class switchee {
    public static void main(String[] args) {
        System.out.println("enter the number");
        Scanner sc =new Scanner(System.in);
        int a=sc.nextInt();

        // if (a==1){
        //     System.out.println("hellow");
        // } else if(a==2){
        //     System.out.println("namaste");
        // } else if(a==3){
        //     System.out.println("banjour");
        // }else {
        //     System.out.println("Invalid");
        // }
        switch(a) {
            case 1:System.out.println("hellow");
            break;
            case 2:System.out.println("namste");
            break;
            case 3:System.out.println("banjour");
            break;
            default:System.out.println("Invalid");
         }
    }
}

