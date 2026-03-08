import java.util.Scanner;

public class pentagon {
    public static int getPentagonal(int n){
        for(int i=1; i<=n; i++){
            int s = i*(3*i-1)/2;
            System.out.print(s+ " ");
            if(i%10==0){
                System.out.println();
            }
            
        }
        return 0;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number:");
        int n=sc.nextInt();
        getPentagonal( n);
    }
    
}
