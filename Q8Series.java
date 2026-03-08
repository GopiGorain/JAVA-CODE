import java.util.*;
public class Q8Series {
    public static void main(String[] args)
    {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the number : ");
        int n=sc.nextInt();
        int sum=0;
        for(int i=1;i<=n;i++)
        {
            System.out.print("(");
            for(int j=1;j<=i;j++)
            {
                sum+=j;
                System.out.print(j );
                if(j!=n){
                    System.out.print("+");
                }
                
            }
            System.out.print(")+");
        }
        System.out.println(" = "+sum);
        sc.close();
    }
}
