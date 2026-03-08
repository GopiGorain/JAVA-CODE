import java.util.*;

public class repeatedString {
    public static int count(String str,char c)
    {
        int count=0;
        for(int i=0;i<str.length();i++)
        {
            if(str.charAt(i)==(c))
            {
                count++;
                
            }
        }
        
        return count;

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter the string:");
        String str=sc.nextLine();
        System.out.println("Enter the char you want to search:");
        char c=sc.next().charAt(0);

        System.out.println(count(str, c));
    }
}
