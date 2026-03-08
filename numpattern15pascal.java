import java.math.* ;
public class numpattern15pascal 
{
    public static void main(String[] args) {
        int n=4;
        for(int i =0;i<=n;i++)
        {
            for(int j=n;j>=i;j--)
            {
                System.out.print(" " );
            }
            for(int j=0;j<=i;j++)
            if(i==j)
            {
                
                int c=(int)Math.pow(11,j);
                System.out.print( c+" ");
            }
            System.out.println();
        }
    }
}
