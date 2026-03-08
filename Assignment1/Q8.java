package Assignment1;

interface Flyable{
    public void fly();
}
interface Swimmable{
    void swim();
}
class Duck implements Flyable,Swimmable{

    public void fly(){
        System.out.println("flying not flying");
    }
    public void swim(){
        System.out.println("Swimming or not swimming");
    }
    String name;
    Duck(String name)
    {
        this.name=name;
    }
    void displayDetails(){
        System.out.println(this.name);
        swim();
        fly();
    }
}
public class Q8 {
    public static void main(String[] args) {
        Duck d=new Duck("kuqi");
        d.fly();
        d.swim();
        d.displayDetails();
    }
}
