public class gcdNoMethod {
    public static void main(String[] args) {
        int a=20;
        int b=30;
        while((a%=b) !=0 &&(b%=a) != 0);
        {
            System.out.println(a+b);
        }
    }
}
