public class spiralOrder2DMatrix {
    public static void main(String[] args) {
        int arr[][]={{1,2,3},
                        {4,5,6},
                    {7,8,9}};
                    int n=arr.length;

                    System.out.println("Order of matrix is : ");
                    int rs=0,re=n-1,cs=0,ce=n-1;
                while(rs<=re && cs<=ce)
                {
                    for(int i=rs;i<re;i++)
                    {
                        System.out.print(arr[rs][i]+ " ");
                    }
                    rs++;
                    for(int i=cs;i<ce;i++)
                    {
                        System.out.print(arr[i][ce]+ " ");
                    }
                    ce--;
                    for(int i=re;i>rs;i--)
                    {
                        System.out.print(arr[re][i]+ " ");
                    }
                    ce--;
                    for(int i=ce;i>cs;i--)
                    {
                        System.out.print(arr[i][ce]+ " ");
                    }
                    ce++;

                    System.out.print(" ");
                }

    }
}
