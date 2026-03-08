package bank;

import java.util.Scanner;

class Shape {
  public void area(int l,int h)
  {
   System.out.println(1/2*l*h);
  }
  // final int x=5;  
  // final double Pi=3.14;
}



public class OOPs{
    public static void main(String[] args)
    {
     // Scanner 
      bank.Account account1=new bank.Account();
      account1.name="customer1";

      // Shape s=new Shape();
      // s.x=3;                      //can not assign new becs of final keyword
      // System.out.println(s.x);
    }
    
}
