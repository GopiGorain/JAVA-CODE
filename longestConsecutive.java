public class longestConsecutive {
    // public static int longestConsecutive(int[] arr) {
        // code here
        // int c,x=0,max=0,n=arr.length;
        // for(int i=0;i<n;i++)
        // {
        //     x=arr[i];
        //     c=1;
        //     for(int j=0;j<n;j++)
        //     {
        //         if(arr[j]==x+1)
        //         {
        //             c=c+1;
        //             x=x+1;
        //             j=0;
        //         }
        //     }
        //     max=Math.max(max,c);
        // }
        // return max;
    //}
    public static boolean linearSearch(int []a, int num) {
        int n = a.length; //size of array
        for (int i = 0; i < n; i++) {
            if (a[i] == num)
                return true;
        }
        return false;
    }
    // Function to return length of longest subsequence of consecutive integers.
    public static int longestConsecutive2(int[] a) {
        // code here
        
     
       int n = a.length; //size of array
        int longest = 1;
        //pick a element and search for its
        //consecutive numbers:
        for (int i = 0; i < n; i++) {
            int x = a[i];
            int cnt = 1;
            //search for consecutive numbers
            //using linear search:
            while (linearSearch(a, x + 1) == true) {
                x += 1;
                cnt += 1;
            }

            longest = Math.max(longest, cnt);
        }
        return longest;
    
    }
    public static void main(String[] args) {
        int arr[]={6,100,5,3,4,2,300,1};

       // longestConsecutive(arr);
        System.out.println(longestConsecutive2(arr));

    }
}
