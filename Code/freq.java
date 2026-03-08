public class freq {
    public static void main(String[] args) {
        int arr[] = {5,5,1,1,2,2,3,1,2};
        int n = arr.length; 

        int max = arr[0];
        for(int i=0;i<n;i++) if(arr[i]>max) max = arr[i];


        int freq[] = new int[max+1];

        for(int i=0;i<n;i++)
        {
            freq[arr[i]]++;
        }
        
        for(int i=0;i<max+1;i++)
        {
            if(freq[i] != 0)
            {
                System.out.println(i + "-->" + freq[i]);
            }
        }
    }
}
