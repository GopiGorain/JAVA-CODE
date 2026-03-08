public class RecursionPractice {
    public static void main(String[] args) {
       // System.out.println(fun(1,10));
    fun(10,0);

    }
   // int rem=0;
    static void fun(int i,int n)
    {
        if(n==i)
        {
            return ;
        }
         
         fun(i-1,n);
         System.out.println(i);
    }
}
 