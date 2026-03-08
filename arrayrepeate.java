public class arrayrepeate
{
    public static void main(String[] args) 
    {
        int[] arr={1,2,3,1,5};
        for(int i=0;i<=arr.length-1;i++)
        {
            int temp=arr[i];
            for(int j=1+i;j<=arr.length-1;j++)
            {
                if(temp==arr[j])
                {
                    System.out.println(temp);
                }
            }
            //System.out.print(temp);
        }   
    }
}
