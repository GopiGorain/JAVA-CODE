public class setMatrixZero {
    public static void markrow(int [][]arr,int n,int m,int i)
    {
        for(int j=0;j<m;j++)
        {
            if(arr[i][j] !=0)
            {
                arr[i][j]=-1;
            }
        }
    }
      public static void markcol(int [][]arr,int n,int m,int j)
    {
        for(int i=0;i<n;i++)
        {
            if(arr[i][j] !=0)
            {
                arr[i][j]=-1;
            }
        }
    }
   
    public static void markZero(int[][] arr,int n,int m)
    {
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<m;j++)
            {
                if(arr[i][j]==0)
                {
                  markrow(arr,n,m,i);
                  markcol(arr,n,m, j);
                }
            }
        }
    }
     public static void setZero(int[][] arr,int n,int m)
    {
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<m;j++)
            {
                if(arr[i][j]==-1)
                {
                   arr[i][j]=0;
                }
            }
        }
    }
    public static void main(String[] args) {
        int[][] arr={
            {1,1,1},
            {1,0,1},
            {1,1,1}
        };
        int n=3;
        int m=3;
        markZero(arr, n,m);
       setZero(arr, n, m);
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<m;j++)
            {
               
                    System.out.print(arr[i][j] + " ");
                
            }
            System.out.println();
        }
    }
}
