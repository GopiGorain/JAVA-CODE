public class swap 
{
    public static void main(String[] args) 
    {
        int a=10;
        int b=20;
        System.out.println(a);
        System.out.println(b);

        System.out.println("after swap-");
        //int temp=a;
        a=a+b;
        b=a-b;
        a=a-b;

        System.out.println(a);
        System.out.println(b); 
    }  
}
