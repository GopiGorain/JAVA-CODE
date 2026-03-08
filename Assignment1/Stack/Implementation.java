import java.util.Scanner;
import java.util.Stack;

public class Implementation {
    int stack[]=new int[5];
    int top=-1;
    public static void push()
    {
        int a=4;
        
        if(top==-1)
        {
            System.out.println("OverFlow");
        }
        else 
        {
            top++;
            stack[top]=a;
        }
    }
    public static void pop()
    {
       // int b=8;
        if(top==-1)
        {
            System.out.println("underflow");
        }
        else
        {
            int item=stack[top];
            top--;
            System.out.println( "poped : "+ item);
        }
    }
    public static void peek()
    {
        if(top==-1)
        {
            System.out.println("stack is empty");
        }
        else
        {
            System.out.println("peeked : "+stack[top]);
        }
    }
    public static void display()
    {
        for(int i=top;i>0;i--)
        {
            System.out.print("stack[top]"+" ");
        }
    }
    public static void main(String[] args) {
        //Stack<Integer> st=new Stack<>();
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your choose: ");
        int n=sc.nextInt();
        
        //st.push();
        System.out.println("1.push 2.pop 3.peek 4.display");
        switch(n)
        {
            case 1:
                push();
            case 2:
                pop();
            case 3:
                peek();
            case 4:
                display();
        }
    }
}
