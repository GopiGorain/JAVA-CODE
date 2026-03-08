package bank;

public class Constructor { //constructor- are called to initialise values 
    // int x,y;
    // public Constructor(int y) //as many as paramater i want i can take it.
    // {
    //     x=y;
    // }
    // public void print()
    // {
    //     System.out.println(x);
    // }
int modelYear;
String modelName;
 public Constructor(int year,String name)
{
    modelName=name;
    modelYear=year;
}

    public static void main(String[] args) {
        Constructor ob=new Constructor(1996,"Hurricane");
        // ob.print();
        // //or
         System.out.println(ob.modelName+" "+ob.modelYear);
    }    
}
