import java.util.*;
public class calculator {
    public static void main(String[] args) {
        System.out.println("Enter your choice");
        Scanner sc = new Scanner(System.in);
        int c= sc.nextInt();
        int a=sc.nextInt();
        int b=sc.nextInt();
        int sum=0,multi=0,sub=0,mod=0,div=0;
        
        if(c==1)
        {
            sum=a+b;
            System.out.println(sum);
        }else if(c==4){
            multi=a*b;
            System.out.println(multi);
        }else if(c==3){
            div=a/b;
            System.out.println(div);
        }else if(c==2){
            sub=a-b;
            System.out.println(sub);
        }else if(c==5){
            mod=a%b;
            System.out.println(mod);
        }

    }
    
}
