import java.util.Scanner;

public class Q9Series {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the number : ");
        int n=sc.nextInt();
        double sum=0,sum2=0;

        for(int i=1;i<=n;i++)
        {
            sum+=1/Math.pow(i,2);
           // sum2+=1.0/(i*i);
        }
        System.out.println(sum);
        System.out.println(sum2);
    }
}
