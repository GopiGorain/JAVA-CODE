import java.util.*;
 class complex {
    int real;
    int imgNo;

    Scanner sc=new Scanner(System.in);
     void setData(){
        this.real=sc.nextInt();
        this.imgNo=sc.nextInt();

    }
     void Display()
    {
        System.out.println(this.real +"i "+this.imgNo);
    }
    public complex add(complex c1,complex c2)
    {
        complex res=new complex();
        //complexOOPS res=newcomplexOOPS();

        res.real=c1.real +c1.real;
        res.imgNo=c2.imgNo+c2.imgNo;
        return res;
    }
}
public class Test{
    public static void main(String[] args) {
        complex c1=new complex();
        complex c2=new complex();
        
        System.out.println("Enter the 1st number:");
        c1.setData();
        c1.Display();

        System.out.println("Enter the 2st number:");
        c2.setData();
        c2.Display();
        
        complex res=new complex();
        res=res.add(c1,c2);

        System.out.println("The sum is : ");
        res.Display();
    }
}
