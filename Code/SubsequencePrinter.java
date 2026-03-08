public class SubsequencePrinter {
    public static void printAllSubsequences(int[] arr) {
        int n = arr.length;
        int totalSubsequences = 1 << n; // 2^n possibilities

        for (int mask = 0; mask < totalSubsequences; mask++) {
            System.out.print("{ ");
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) != 0) 
                {
                    System.out.print(arr[i] + " ");
                }
            }
            System.out.println("}");
        }
    }

    public static void main(String[] args) {
        int[] inputArray = {1, 2, 3};
        printAllSubsequences(inputArray);
    }
}

