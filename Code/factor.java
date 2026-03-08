import java.util.*;
public class factor {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter the value : ");
        int n=sc.nextInt();
        int c=0;
        System.out.print("Factor are :");
        for(int i=1;i<=n;i++){
            if(n%i==0)
            {
                System.out.print(i +" ");
                c++;
            }
        }
        System.out.println();
        if(c==2)
        {
            System.out.println("Prime");
        }


    }
}
