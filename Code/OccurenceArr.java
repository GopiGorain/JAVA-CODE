import java.util.*;
public class OccurenceArr {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("ENTER THE NUMBER OF ELEMENTS :");
        int n=sc.nextInt();

        int arr[]=new int[n];
        boolean arr1[]=new boolean[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
            arr1[i]=false;
        } 
        for(int i=0;i<n;i++)
        {
            
            if(!arr1[i])
            {
                int c=0;
            
                for(int j=0;j<n;j++)
                {
                    if(arr[i]==arr[j])
                    {
                        c++;
                        arr1[i]=true;
                    }
                }
                System.out.println("Occurence of element of "+arr[i]+" : "+c );
            }
           
        }
    }
}
