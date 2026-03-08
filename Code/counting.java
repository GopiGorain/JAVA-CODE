import java.util.Scanner;

public class counting {
    public static void count(int num)
    {
        if(num==10)
        {
            System.out.println(num);
            return ;
        }

        
        System.out.print(num +" ");
        num+=1;
        count(num);
        
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a num.");
        int num=sc.nextInt();
        count(num);
        // for (int i = 1; i <= 10; i++) {
        //     System.out.println(i);
        // }
       //System.out.println(num);
    }
}
