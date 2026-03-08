package Assignment1;
import java.util.Scanner;


class Complex{
    int real;
    int imag;
    Scanner sc=new Scanner(System.in);

    void setData(int real,int imag)
    {
        this.real=sc.nextInt();
        this.imag=sc.nextInt();
    }
    void display()
    {
        System.out.println(this.real+"i " +this.imag );
    }

    public Complex add(Complex c1,Complex c2)// wrong-sum not getting printed
    {
        Complex res1=new Complex();
        res1.real=c1.real+c2.real;
        res1.imag=c1.imag+c2.imag;
        return res1;
    }
}
public class Q2 {
    public static void main(String[] args) {

        
        Complex c1=new Complex();
        Complex c2=new Complex();

        System.out.println("Enter the the real and imaginary:");
        c1.setData(2,4);
        c1.display();

        System.out.println("Enter the the real and imaginary:");
        c2.setData(3,5);
        c2.display();

        

        Complex res1=new Complex();
        res1=res1.add(c1, c2);
       // res1.display();

        System.out.println("sum");
        res1.display();   
    }
}
