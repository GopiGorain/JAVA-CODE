import java.util.*;
public class holorect {
    public static void main(String[] args) {
        System.out.println("enter the value of n");
        System.out.println("enter the value of m");
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();
        int m=sc.nextInt();

        for(int i=1;i<=n;i++){
            for (int j=1;j<=m;j++){
            if(i==1 ||i==n|| j==1|| j==m){
                System.out.print("*");
            }else{
                System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    
}
