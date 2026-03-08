package bank;

abstract class Main
{
    public String fname="Gopi";
    public int age=19;
    public abstract void study(); 
}

class student extends Main
{
    public int passYear=1979;
    public void study(){
        System.out.println("Studying all day long");
    }
}


public class AbstractClass {
    public static void main(String[] args) {
        student s=new student();
        s.study();
        
    }
}
