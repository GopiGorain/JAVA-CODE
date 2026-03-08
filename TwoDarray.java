import java.util.*;
public class TwoDarray {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int[][] arr = { { 1, 2,7 }, { 3, 4} };
        // int arr[][]=new int[2][3];
        // for(int i=0;i<arr.length;i++)
        // {
        //     for(int j=0;i<arr.length;i++)
        //     {
        //         arr[i][j]=sc.nextInt();
        //     }
        // }
        for(int i=0;i<arr.length;i++)
        {
            for(int j=0;j<3;j++)
            {
                System.out.print(arr[i][j] +" ");
            }
            System.out.println();
        }
    }
}
