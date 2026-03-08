public class pattern3stair {
    public static void main(String[] args) {                    ///why
        int n=4;

        // //outer loop
        // for(int i=1;i<=n;i++)
        // {
        //     //inner loop
        //     for(int j=1;j<=i;j++)
        //     {
        //         System.out.print("*");
            
        //     }
        //     System.out.println();
        // }
        int rows = 5;
        int space = rows - 1;
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= space; j++) {
                System.out.print(" ");
            }
            space--;
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}

