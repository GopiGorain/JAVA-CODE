public class CountSentenceWord {
    public static void main(String[] args) {
        String str="i am boy";
        int c=0;
       for( int i=0;i<str.length();i++){
        if(str.isEmpty() || str==null)
        {
            System.out.println(0);
        }
         if(str.charAt(i)==' ' && str.length()!=i)
         {
            c++;
         }
       }

       System.out.println(c);
    }
}
