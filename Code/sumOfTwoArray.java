public class sumOfTwoArray 
{
    public static void main(String[] args)
    {
        int[] arr1={1,2,3,4,5};
        int[] arr2={2,3,4,2,6};
        int sum=0;
        for(int i=0;i<arr1.length;i++)
        {
            for(int j=i;j<=i;j++)
            {
                sum=arr1[i] +arr2[j];
                System.out.print(sum + " ");
            }
        }
    }
}
