//Write a function that takes a string as input and returns the reversed string.



public class B4 
{
    public static void strRev(String originalStr)
    {
        
        String reversedStr = "";
        for (int i = 0; i < originalStr.length(); i++) {
            reversedStr = originalStr.charAt(i) + reversedStr;
        }
        System.out.println("Reversed string: " + reversedStr);
    }
    public static void main(String[] args) 
    {
        String originalStr = "Reversed";
        strRev(originalStr);
    }
}
