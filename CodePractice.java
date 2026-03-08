public class CodePractice {
    //int mul=1;
    public static int digit(int num)
    {
        if(num<10)
        {
            return num;
        }
        return (num%10)*digit(num/10);
    }



    public static void main(String[] args) {
        int temp=digit(5131);
        System.out.println(temp);

    }
}
