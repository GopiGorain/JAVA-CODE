public class removeSpecificElement 
{
    public static void main(String[] args) 
    {
        int[] arr={1,4,2,4,5,2,3};
        System.out.println("the element after you removed:");
        int a=5;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]!=a)
            {
                System.out.println(arr[i]);
            }
        }
    }   
}
