import java.util.Scanner;

public class palindromeString {
    public static int ispalindrome(String str,int n)
    {
        
        int c=0;
        for (int i = 0; i < n; i++) {
            if(str.charAt(i)==str.charAt(n-i-1))
            {
                c++;
            }
        }
        return c;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number: ");
        String s=sc.nextLine();
        int n=s.length();
        int p=ispalindrome(s,n);
        if(n==p)
        {
            System.out.println("palindrome string");
        }else{
            System.out.println("not a palindrome string");
        }
    }
}
