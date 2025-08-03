public class MaximumSubarraySum {

    // TC ---> O(N*N*N)
    // SC ---> O(1)
    private static int bruteForceApproach(int[] arr){
        int maxSum = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i; j < arr.length; j++) {
                int sum = 0;
                for (int k = i; k <= j; k++) {
                    sum+=arr[k];
                }
                maxSum = Math.max(maxSum, sum);
            }
        }
        return maxSum;
    }

    // TC ---> O(N*N)
    // SC ---> O(1)
    private static int betterApproach(int[] arr){
        int maxSum = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            int sum = 0;
            for (int j = i; j < arr.length; j++) {
                sum+=arr[j];
                maxSum = Math.max(maxSum, sum);
            }
        }
        return maxSum;
    }


    private static int optimalApproach(int[] arr){
        int maxSum = Integer.MIN_VALUE;
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
            if (sum > maxSum) {
                maxSum = sum;
            }
            if (sum < 0) {
                sum = 0;
            }
        }
        return maxSum;
    }
    public static void main(String[] args) {
        int[] arr = { -2, 1, -3, 4, -1, 2, 1, -5, 4};
        // int maxSum = bruteForceApproach(arr);
        // int maxSum = betterApproach(arr);
        int maxSum = optimalApproach(arr);
        System.out.println("The maximum subarray sum is: " + maxSum);
    }
}
