public class hollowbutterfly
{
    public static void main(String[] args) 
    {
        int n=5;
        for(int i=1;i<=n;i++)
        {
            for(int j=1;j<=i;j++)
            {
            if(j==1 || j==i){
            
                System.out.print("*");
            }else{
                System.out.print(" ");
            }
        }
            for(int k=1;k<=n-i;k++)
            {
                System.out.print(" ");
            }
            for(int k=1;k<=n-i;k++)
            {
                System.out.print(" ");
            }
            for(int k=1;k<=n;k++)
            {
            if(k==1 || k==i)
                System.out.print("*");
            else
                System.out.print(" ");
            }
                
            System.out.println();
        }
        for(int i=n;i>=1;i--)
        {
            for(int j=1;j<=i;j++)
            {
            if(j==1 || j==i)
            
                System.out.print("*");
            else
                System.out.print(" ");
            }
            for(int k=1;k<=n-i;k++)
            {
                System.out.print(" ");
            }
            for(int k=1;k<=n-i;k++)
            {
                System.out.print(" ");
            }
            for(int k=1;k<=n;k++)
            {
            if(k==1 || k==i)
                System.out.print("*");
            else
                System.out.print(" ");
            }
            
            System.out.println();
        }
    }
}
