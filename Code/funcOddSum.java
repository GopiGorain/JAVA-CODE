import java.util.*;
public class funcOddSum 
{
    public static void oddSum(int sum)
    {
        System.out.println(sum);
        return ;
    }
    public static void main(String[] args) 
    {
        int sum=0;
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the value");
        int n=sc.nextInt();
        for(int i=1;i<=n;i++)
        {
            if(i%2!=0){
            sum=sum+i;
            }

            
            //oddSum(sum);
        }
        System.out.println("sum is");
        oddSum(sum);

    }

}
