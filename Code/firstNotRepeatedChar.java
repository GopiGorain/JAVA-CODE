import java.util.Scanner;

public class firstNotRepeatedChar {
    
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the name:");
        String str=sc.nextLine();

        boolean  p=true;
        for(int i=0;i<str.length();i++)
        {
            
            for(int j=0;j<str.length();j++)
            {
                if(i!=j && (str.charAt(i)==(str.charAt(j))))
                {
                     p=false;
                     break;
                }
            }
           if(p)
           {
            System.out.print(str.charAt(i));
            break;
           }

        }
        
    }
}
