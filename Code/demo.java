public class demo 
{
    
    public static void main(String[] args) 
    {
        int[] arr = new int[3];
         arr[0]=1;
         arr[1]=2;
         arr[2]=3;
       for (int i = 0; i < arr.length; i++)
       {
            System.out.print(arr[i]+ " ");
       }
       //Covert string to long and float
       String s="24926696"; 
       long n=Long.valueOf(s);
       System.out.println(n);
       Float f=Float.valueOf(s);
       System.out.println(f);

       //covert long and flat to string
       int j=24;
       String p=Integer.toString(j);
       System.out.println(p);
       
    }
}
