// Given an array of size N-1 such that it only contains distinct integers in the
// range of 1 to N. Find the missing element.



//import java.util.*;
public class missingNumber 
{
    public static void main(String[] args)
    {
        int n=5;
        int[] arr={1,2,3,5};
         int mid=(n*(n+1))/2;
         int sum=0;
         int value;
        for(int i=0;i<arr.length;i++)
        {
            sum+=arr[i];
        }
        value=mid-sum;
        System.out.println(value);
    }
}
