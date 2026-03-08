public class patternFromInsta {
    public static void main(String[] args) {
        int n=6;
        //int p=n;
        int k=1;
        for(int i=1;i<=n;i++)
        {
            int val=k;
            for(int j=1;j<=i;j++)
            {
                System.out.print(val+" ");
                val=val-(n-j);
            }
           // p=n-i+1;
            k=k+(n+1-i);
            System.out.println();
        }
    }
}
