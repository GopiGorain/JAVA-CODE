// Define a function to check if a given string is a palindrome. Example: madam ⟲ madam, racecar ⟲
 //racecar


public class B6 
{
    public static void main(String[] args) 
    {
        String var1 = "HelleH";
      String var2 = "";

      for(int var3 = 0; var3 < var1.length(); ++var3) {
         char var10000 = var1.charAt(var3);
         var2 = "" + var10000 + var2;
      }
      if(var1.equals(var2))
      {
            System.out.println("palindrome string");
      }else{
        System.out.println("non palindrome string");
      }
    }
}
