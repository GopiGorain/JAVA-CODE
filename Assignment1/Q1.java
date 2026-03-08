package Assignment1;

import java.util.*;
class person{
    String name;
    int age;
    void setData(String name ,int age){
        this.name=name;
        this.age=age;
    }
    void displayData()
    {
        System.out.println(this.name+" "+this.age);
    }
}
public class Q1{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        person p1=new person();
        p1.setData("Rohan", 20);
        p1.displayData();
        person p2=new person();
        System.out.println("Enter the name:");
        p2.name=sc.nextLine();
        System.out.println("Enter the age:");
        p2.age=sc.nextInt();
        p1.setData(p2.name, p2.age);
        p2.displayData();
    }
}