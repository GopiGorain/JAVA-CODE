import java.util.*;
public class numberOfDaysInYear {
    public static int numberOfDays(int year)
    {
        //int days=0;
       
            if(year%4==0&&year%100==0 || (year%400==0))
            {
                //days+=366;
                return 366;
            }else{
                //days+=365;
                return 365;
            }
            
        }  
        //return days;
    
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        // System.out.println("Enter the year:");
        // int year=sc.nextInt();
        for(int year=2000;year<=2020;year++)
        {
        System.out.println(year+" has " +" "+numberOfDays(year)+" days");
        }
    }
}
