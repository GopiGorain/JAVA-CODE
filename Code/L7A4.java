import java.util.*;

public class L7A4 {
    
    public static double min(double[] array)
    {
        int n=array.length;
        double  m=array[0];
        for(int i=0;i<n;i++)
        {
            if(array[i]<m)
            {
                m=array[i];
            }
        }
        return m;

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        double array[]=new double[10];
        System.out.println("Enter ten numbers:");
        
        for (int i = 0; i < array.length; i++) {
            array[i]=sc.nextDouble();
        }
         System.out.println("the minimum number :"+ min(array));
    }
}
