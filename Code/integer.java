import java.util.*;
public class integer {
    

	public static void Counters() {
		Scanner sc = new Scanner(System.in);
		int c1=0;
		int c2=0;
		int c3=0;
		char c ;
		
		do {
			System.out.println("Enter a no:");
			int n = sc.nextInt();
			if(n>0) {
				c1++;
			}else if(n<0) {
				c2++;
			}else {
				c3++;
			}
			System.out.println("Do you want to entwe more?(y/n)");
			c=sc.next().charAt(0);
		}while(c=='y' || c=='Y');
		System.out.println("Posiitive nos: " + c1);
		System.out.println("negative nos: "+ c2);
		System.out.println("No of zeros: " + c3);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Counters();

	}

}

