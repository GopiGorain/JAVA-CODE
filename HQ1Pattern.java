public class HQ1Pattern {
    public static void main(String[] args) {
        int n=5;
        for(int i=1;i<=n;i++)
        {
            for(int j=5;j>0;j--)
            {
                if(i==j)
                {
                    System.out.print("* ");
                }else{
                System.out.print(j + " ");
                }
            }
            System.out.println();
        }
    }
}
