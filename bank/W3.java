package bank;

class main{
   // attributes
  void fullThrottle(){
    System.out.println("moving fast1");
  }
  void speed(int sp)
  {
    System.out.println("speed "+sp);
  }
  
    
}
public class W3 {
    static void myMethod()
    {
        System.out.println("Hellow world !");
    }
    public static void main(String[] args) {
        main obj=new main();
        // main obj2=new main();
        // obj2.name="Bappi";                                //we can also change the value of x
        // System.out.println(obj.x);
        // System.out.println(obj2.y +" "+ obj2.name+" "+obj.d);
        // System.out.println();
        obj.fullThrottle();
        obj.speed(200);
    }
}
