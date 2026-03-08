public class RulerPattern 
{
    public static void main(String[] args) 
    {
        String ruler1 = "1";

        // Print the initial line
        System.out.println(ruler1);

        // Build subsequent lines
        for (int i = 2; i <= 4; i++) 
        {
            ruler1 += " " + i + " " + ruler1;
            System.out.println(ruler1);
        }
    }
}