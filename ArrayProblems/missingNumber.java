public class missingNumber {
    
    // Time Complexity:  O(N*N), where N = size of the array+1.
    //                  Reason: In the worst case i.e. if the missing number is N itself, the outer loop will run for N times, 
    //                  and for every single number the inner loop will also run for approximately N times. 
    //                  So, the total time complexity will be O(N2).
    // Space Complexity: O(1)  as we are not using any extra space.
    private static int bruteForceApproach(int[] arr, int N){

        // Outer loop that runs from 1 to N
        for (int i = 1; i <= N ; i++) {
            // flag variable to check
            //if an element exists
            int flag = 0;
            for (int j = 0; j < N-1; j++) {
                if (arr[j] == i) {
                    // i is present in the array:
                    flag = 1;
                    break;
                }
            }
            // check if the element is missing
            //i.e flag == 0:

            if (flag == 0) return i;
        }
        
        // The following line will never execute.
        // It is just to avoid warnings.
        return -1;
    }

    // TC ---> O(N)
    // SC ---> O(1)
    private static int optimalApproach(int[] arr, int N){
        int sum1 = N*(N+1)/2;
        int sum2 = 0;
        for (int i = 0; i < arr.length; i++) {
            sum2+=arr[i];
        }
        return sum1-sum2;
    }
    public static void main(String[] args) {
        int N = 5;
        int arr[] = {1, 2, 4, 5};

        // int ans = bruteForceApproach(arr, N);
        int ans = optimalApproach(arr,N);
        System.out.println("The missing number is: " + ans);
    }
}
