//. Write a Python program that takes the name of a month as input and returns the number of days in
//  that month.
//  Input: The name of the Month: February
//  Output: No. of days: 28/29 days



import java.util.*;
public class B8 
{
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Select the month number :");
        System.out.println("1.JANUARY");
        System.out.println("2.FEBUARY");
        System.out.println("3.MARCH");
        System.out.println("4.APRIL");
        System.out.println("5.MAY");
        System.out.println("6.JUNE");
        System.out.println("7.JULY");
        System.out.println("8.AUGUST");
        System.out.println("9.SEPTEMBAR");
        System.out.println("10.OCTOBER");
        System.out.println("11.NOVEMBER");
        System.out.print("Enter the month :");
        int n=sc.nextInt();

       
        
            if(n==1)
            {
                System.out.println("No. of days :" +31);
            }
            if(n==2)
            {
                System.out.println("No. of days :" +28+"/"+29);
            }
            if(n==3)
            {
                System.out.println("No. of days :" +31);
            }
            if(n==4)
            {
                System.out.println("No. of days :" +30);
            }
            if(n==5)
            {
                System.out.println("No. of days :" +31);
            }
            if(n==6)
            {
                System.out.println("No. of days :" +30);
            }
            if(n==7)
            {
                System.out.println("No. of days :" +31);
            }
            if(n==8)
            {
                System.out.println("No. of days :" +31);
            }
            if(n==9)
            {
                System.out.println("No. of days :" +30);
            }
            if(n==10)
            {
                System.out.println("No. of days :" +31);
            }
            if(n==11)
            {
                System.out.println("No. of days :" +30);
            }
            if(n==12)
            {
                System.out.println("No. of days :" +31);
            }
            else if(n>12){
                System.out.println("Wrong choice");
            }
        

        

    }
}
