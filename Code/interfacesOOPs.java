//interfaces can not have constructor 
//we do not use abstract -we have to use impliments

interface Animal{
    int eyes=2;
    void walk();
}
interface Herbivore{

}
class Horse implements Animal,Herbivore         //multiple inheritance-by interfaces
{   
    public void walk()
    {
        System.out.println("walks on 4 legs");
    }
}
public class interfacesOOPs {
    public static void main(String[] args) {
        Horse horse=new Horse();
        horse.walk();
    }
}
