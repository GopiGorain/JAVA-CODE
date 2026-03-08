package Assignment1;

class Person{
    String name;
    int age;
    Person (String name, int age)
    {
        this.name=name;
        this.age=age;
    } 
}
class Employee extends Person{
    int Eid;
    double salary;
     Employee (String name,int age,int Eid,double salary)
    {
        super( name, age);
        // super.name=name;
        // super.age=age;
        this.Eid=Eid;
        this.salary=salary;
    }
     void empDisplay()
    {
        System.out.println(this.name+" "+this.age+" "+this.Eid+" "+this.salary);
    }
}
public class Q5 {
    public static void main(String[] args) {
       // person p1=new person("gopi", 19);
        Employee e1=new Employee("gopi", 19,123,12343.73);
        e1.empDisplay();
    }   
}
