class Student{
    String name;
    int age;
    public void printInfo()
    {
        System.out.println(this.name);
        System.out.println(this.age);
    }
    // Student(String name,int age)        //normal constructor
    // {
    //     this.name=name;
    //     this.age=age;
    // }

    //copy constructor--take the value from other object
    Student(Student s2)
    {
        this.name=s2.name;
        this.age =s2.age;
    }
    Student(){ // call s1 constructor-No default constructor been created as we have made our own constructor 

    }
}
public class constructor {
    public static void main(String[] args) {
        Student s1=new Student();
        s1.name="GOPI";
        s1.age=19;
        Student s2=new Student(s1);//taking value from s1
        // s1.name="Gopi";
        // s1.age=19;
        s2.printInfo();
    }
}
