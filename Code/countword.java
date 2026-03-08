import java.util.Scanner;

public class countword {
    public static int count(String str,char a)
    {
        int c=0;
        for(int i=0;i<str.length();i++)
        {
            if(a==str.charAt(i)){
                c++;
            }
        }
        return c;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the String:");
        String str=sc.nextLine();
        System.out.println("Enter the number you want to search :");
        char a=sc.next().charAt(0);
        System.out.println(a);
        System.out.println("occurs "+count(str, a));
    }
}
