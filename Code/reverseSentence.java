public class reverseSentence {
    public static void main(String[] args) {
        String str="my name is gopi  gorain";
        int n=str.length();
        System.out.println("Original String -> "+str);
        String str1="";
        for(int i=0;i<n;i++)
        {
            str1+=str.charAt(n-i-1);
        }
        System.out.println("Reversed String -> "+str1);

        String rev="";
        String word="";
        for(int i=0;i<n;i++)
        {
            char ch=str1.charAt(i);
            if(ch!=' ')
            {
                word=ch+word;
            }else{
                rev=rev+word +" ";
                word="";
            }
        }
        rev+=word;
        System.out.println("Reversed Word -> "+rev);
    }
}
