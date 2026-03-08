public class primeRoot {
    public static void main(String[] args) {
        int n=19;
        int c=0;
        for(int i=1;i<=Math.pow(2,i)-1;i++)
        {
            if(n%i==0)
            {
                c++;
                break;
            }
        }
        if(c==2)
        {
            System.out.println("prime:");
        }else{
            System.out.println("non prime:");
        }
    }
}
