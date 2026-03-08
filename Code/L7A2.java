import java.util.Scanner;

public class L7A2 {
    public static void main(String[] args) {
        System.out.println("Enter the number between 1 to 100 :");
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Size:");
        //int n=sc.nextInt();

        int arr[]=new int[100];
        int n=arr.length;
        System.out.print("Enter the elements:");
        int p=0;
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
            p=p+1;
            if(arr[i]==0)
            {
                break;
            }
             //p=p+1;
        }
        //int c=0;
        for(int i=0;i<p-1;i++)
        {
            int c=0;
            for (int j = 0; j < p; j++) {
                
                if(arr[i]==arr[j])
                {
                    c++;
                }
               
            }
            if(arr[i]==0)
                {
                    break;
                }
            if(c>1)
            System.out.println(arr[i]+" occurs "+c+" times");
            else
            System.out.println(arr[i]+" occurs "+c+" time");
        }
        sc.close();
    }
}
