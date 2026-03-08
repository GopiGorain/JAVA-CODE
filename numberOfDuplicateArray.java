public class numberOfDuplicateArray 
{
    public static void main(String[] args)
    {
        int[] arr={2,2,3,4,5,4,5};
        int c=0;
        for(int i=0;i<arr.length;i++)
        {
            for(int j=i+1;j<arr.length;j++)
            {
                if(arr[i]==arr[j])
                {
                    c=c+1;
                }
            }
        }
        System.out.println("Number of duplicate value:"+c);
    }
}
