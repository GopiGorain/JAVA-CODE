package Assignment1;
class Employee{
    String name;
    double salary;
    Employee(String name,double salary)
    {
        this.name=name;
        this.salary=salary;
    }
    void displayEmployeeInfo(){
        System.out.println(this.name+" "+this.salary);
    }
}
class Manager extends Employee{
    String department;
    Manager(String name,double salary,String department)
    {
        super(name,salary);
        this.department=department;
    }
    void displayManagerDetails(){
        super.displayEmployeeInfo();
        System.out.println(this.department);
    }
    
}
public class Q9 {
    public static void main(String[] args) {
        Manager m=new Manager("Gopi", 12345.5, "Computer Department");
    m.displayManagerDetails();
    }
    
}
