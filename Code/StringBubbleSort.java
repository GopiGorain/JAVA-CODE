public class StringBubbleSort {
    public static void main(String[] args) {
        String s = "madam";
        Integer n = s.length();

        Boolean b = true;
        
        for(int i=0;i<n/2;i++)
        {
            if(s.charAt(i) != s.charAt(n-i-1))
            {
                System.out.println("Not palindrome");
                b = false;
            }
        }
        if(b)
            {
                System.out.println(" plindrome");
            }



        


        

        
    }
}



