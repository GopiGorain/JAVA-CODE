import java.util.ArrayList;

public class spiralMatrix {
    static void spiralmatrix(int[][]arr)
    {
        int n=arr.length;
        int m=arr[0].length;

        int left=0;
        int right=m-1;
        int top=0;
        int buttom=n-1;
        ArrayList<Integer> list=new ArrayList<>();
        while(top<=buttom && left<=right)
        {

        
            for(int i=left;i<=right;i++)
            {
                list.add(arr[top][i]);
            }
            top++;

            for(int i=top;i<=buttom;i++)
            {
                list.add(arr[i][right]);
            }
            right--;

            if(top<=buttom)
            {
                for(int i=right;i>=left;i--)
                {
                    list.add(arr[buttom][i]);
                }
            }
            buttom--;

            if(left<=right){
                for(int i=buttom;i>=top;i--)
                {
                    list.add(arr[i][left]);
                }
            }
                left++;
        }

        for(int i=0;i<list.size();i++)
        {
            System.out.print(list.get(i) +" ");
        }

    }
    public static void main(String[] args) {
       /*int arr[][]={ {1,2,3,4},
                    {12,13,14,5},
                    {11,16,15,6},
                    {10,9,8,7}}; */ 
                int arr[][]={{1,2,3,4},
                {5,6,7,8},
                {9,10,11,12}};

                    spiralmatrix(arr);
    }
}
