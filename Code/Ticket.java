import java.util.Scanner;

public class Ticket {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter 1.economic   2.bussiness ");
        int n=sc.nextInt();
        double te=10000;
        double tb=te+(50.0/100)*te;
        System.out.println("enter age");
        int age=sc.nextInt();
        switch (n) {
            case 1:
                
                if(age<12)
                {
                    te=te-((50.0/100)*te);
                    System.out.println("Ticket price :"+te);
                }
                else if(age>=12 && age <60)
                {
                    System.out.println("Ticket price :"+te);
                }
                else{
                    te-=(25.0/100)*te;
                    System.out.println("Ticket price :"+te);
                }
                break;
                case 2:
               
                if(age<12)
                {
                    tb-=(50.0/100)*tb;
                    System.out.println("Ticket price :"+tb);
                }
                else if(age>=12 && age <60)
                {
                    System.out.println("Ticket price :"+tb);
                }
                else{
                    tb-=(25.0/100)*tb;
                    System.out.println("Ticket price :"+tb);
                }
                break;
            default:
                break;
        }
    }
}
