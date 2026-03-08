import java.util.*;
public class usernumber 
{
    public static void numbers(int num
    {
        
       int c1=0;int c2=0;int c3=0;
            if(num>0)
            {
                c1= c1+1;
                System.out.println("positive");
                System.out.println(c1);
            }
            else if(num<0)
            {
                c2=c2+1;
                System.out.println("negative");
                System.out.println(c2);
            }
            else if(num==0)
            {
                c3=c3+1;
                System.out.println("zero");
                System.out.println(c3);
            }
        
    }


    public static void main(String[] args) 
    {
        Scanner sc =new Scanner(System.in);
        int num=sc.nextInt();
      
        numbers(num);


    }
}
