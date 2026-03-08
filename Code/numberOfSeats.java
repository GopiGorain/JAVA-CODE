import java.util.*;
public class numberOfSeats {
    public static void main(String[] args) {
        {
            Scanner sc=new Scanner(System.in);
            System.out.println("enter the number of girls:");
            int n=sc.nextInt();
            System.out.print("enter the number of boys:");
            int m=sc.nextInt();
            System.out.print("enter no. student stay in one hostel :");
            int k=sc.nextInt();
            int room1=n/k;
            int room2=m/k;
            if(n%k!=0)
            {
                room1+=1;
            }
            if(m%k!=0)
            {
                room2+=1;
            }
            int totalroom=room1+room2;
            System.out.print("Total room : "+totalroom);
        }
    }
}
