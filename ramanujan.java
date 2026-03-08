import java.util.*;
public class ramanujan {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    for(int a = 0; a <= n; a++)
       {
           for(int b = 0; b <= n; b++)
           {
               for(int c = 0; c <= n; c++)
               {
                  for(int d = 0; d <= n; d++)
                  {
                       if ((a != b) && (a != c) && (a != d) && 
                           (b != c) && (b != d) && (c != d))
                       {
                           int x = (int)Math.pow(a, 3) +
                                   (int) Math.pow(b, 3);
                           int y = (int)Math.pow(c, 3) +
                                   (int) Math.pow(d, 3);
                           if ((x) == (y))
                           {                               
   System.out.println(a+" ^3+ "+b+" ^3= "+c+" ^3+ "+d+" ^3 ");
                           }
                       }
                   }
               }
           }
       }
    }
    }
