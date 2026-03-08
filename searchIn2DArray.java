public class searchIn2DArray {
    public static void main(String[] args) {
        int arr[][]={{1,2,3},
                        {2,6,4}};
                        int k=6;
        for(int i=0;i<2;i++)
        {
            for(int j=0;j<3;j++)
            {
                if(arr[i][j]==k)
                {
                    System.out.println(i+ " "+ j);
                }
            }
        }
    }
}
