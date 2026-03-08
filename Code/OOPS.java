class Pen{
    String colour;
    String type;
    
    public void write()
    {
        System.out.println("Writing something ");
    }
    
    public void printColour()
    {
        System.out.println(this.colour);
    }
}
class Student{
    String name;
    int age;
    String std;
    String section;

    // public  void study()
    // {
    //     System.out.println("Data of student:");
    // }
    public  void printStudent(){
        System.out.println(this.name);
        System.out.println(this.age);
        System.out.println(this.std);
        System.out.println(this.section);
    }

}

public class OOPS
{
	public static void main(String[] args) {
	    // Pen pen1=new Pen();//object
		
		// pen1.colour="blue";
		// pen1.type="ball";
		
        // Pen pen2=new Pen();//object

        // pen2.colour="black";
        // pen2.type="gel";

		// pen1.printColour();
        // pen2.printColour();
		// pen1.write();

        Student student=new Student();
        student.name="GOPI";
        student.age=19;
        student.section="24E1K3";
        student.std="B.TECH";
       // student.printStudent();
        student.printStudent();
	}
}
