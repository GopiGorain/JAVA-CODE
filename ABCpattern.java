//import java.util.*;
public class ABCpattern 
{
    public static void main(String[] args) 
    {   
              for(int i=1;i<=8;i++)
              {
                  char n='A';
                  //char p='A';
                  for(int j=1;j<=8-i;j++)
                  {
                    System.out.print(n++);
                  }

                  for(int j=1;j<=i-1;j++)
                  {
                    System.out.print(" ");
                  }
                  for(int j=0;j<i-1;j++)
                  {
                    System.out.print(" ");
                  }
                  for(int j=9-i;j>=1;j--)
                  {
                    System.out.print(n--);
                  }
                  //System.out.println();
                  System.out.println(); 
              }
  }
}
