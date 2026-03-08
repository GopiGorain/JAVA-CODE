public class abc1pattern {
    public static void main(String[] args) {
        int n=5;
        
        for(int i=1;i<=n;i++)
        {
            char a='A';
            for(int j=1;j<=i;j++)
            {
                System.out.print(a++ + " ");

            }
            System.out.println();
        }
    }
}
