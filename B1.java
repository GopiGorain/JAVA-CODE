//Write a Python function to find the first, second and third greatest digit in a number.
//  Sample Number: 6328
//  Expected Output: 8, 6, 3


import java.util.Scanner;
public class B1 
{
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter no-");
        int num=sc.nextInt();
        int[] max=new int[5];
        int i=0;
        while(num>0)
        {
            int p=num%10;
            max[i]=p;
            //System.out.println(max[i]);
            i++;
            num/=10;
        }
        //int[] max1=new int[5];

        for(int j=0;j<max.length;j++)
        {
            for(int k=1;k<(max.length-j);k++)
            {
                if(max[k-1]<max[k])
                {
                    int temp=max[k-1];
                    max[k-1]=max[k];
                    max[k]=temp;
                }
            }
        }
        for(int j=0;j<3;j++)
        {
            System.out.println(max[j]);
        }
       
        
    }
}
/* if(max[j]>max1)
{
    max1=max[j];
}
if(max[j]<max1 && max[j]>max2)
{
    max2=max[j];
}
if(max[j]<max1 && max[j]<max2 && max[j]>max3)
{
    max3=max[j];
}
*/
