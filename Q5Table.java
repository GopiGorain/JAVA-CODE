import java.util.Scanner;

public class Q5Table {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter 1st number : ");
        int n=sc.nextInt();
        System.out.println("Enter 2nd number : ");
        int p=sc.nextInt();
        
        for(int i=n;i<=p;i++)
        {
            System.out.println("Multiplication of "+i);
            //int fact=1;
            for(int j=1;j<=10;j++)
            {
                System.out.println(i+" X "+j+" is ="+i*j);
            }
                System.out.println(); 
        }
    }
    //sc.close();
}
