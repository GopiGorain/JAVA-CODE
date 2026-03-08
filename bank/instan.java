package bank;
class Animal {  
}
class Dog extends Animal
public Dog(String name,String color,String bread)
{
    System.out.println(name +" is a  "+color+" coloured "+ bread +" Animal.");
}
}
public class instan{
    public static void main(String[] args) {
        Dog d=new Dog("scooby","brown" ,"labrador");
        Dog d1=null;
        System.out.println(d instanceof Dog);
        System.out.println(d instanceof Animal);
        System.out.println(d1 instanceof Dog);
    }
}