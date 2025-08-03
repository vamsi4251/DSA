public class LongestSubarrayWithSumK {

    // TC ---> O(N*N*N)
    // SC ---> O(1)
    private static int bruteForceApproach(int[] arr, int k){
        int len = 0;
        for (int i = 0; i < arr.length; i++) { // starting index
            for (int j = i; j < arr.length; j++) {// ending index
                // add all the elements of
                // subarray = a[i...j]:
                int sum = 0; 
                for (int K = i; K <= j; K++) {
                    sum+=arr[K];
                }
                if (sum == k) {
                    len = Math.max(len, j-i+1);
                }
            }
        }
        return len;
    }


    // TC ---> O(N*N)
    // SC ---> O(1)

    private static int betterForceApproach(int[] arr, int k){
        int len = 0;
        for (int i = 0; i < arr.length; i++) { // starting index
            long sum = 0; // Sum variable
            for (int j = i; j < arr.length; j++) { // ending index
                // add the current element to
                // the subarray a[i...j-1]:
                sum += arr[j];

                if (k == sum)
                    len = Math.max(len, j - i + 1);
            }
        }
        return len;
    }


    // TC ---> O(2N)
    // SC ---> O(1)
    private static int optimalApproach(int[] arr, int k){
        int left = 0, right = 0;
        int sum = arr[0];
        int maxLen = 0;
        int n = arr.length;
        while (right < n) {
            while (left <= right && sum > k) {
                sum-=arr[left];
                left+=1;
            }
            if (sum == k) {
                maxLen = Math.max(maxLen, right - left + 1);
            }
            right+=1;
            if (right < n) {
                sum+=arr[right];
            }
        }
        return maxLen;
    }
    public static void main(String[] args) {
        int[] arr = {2, 3, 5, 1, 9};
        int k = 10;
        int len = bruteForceApproach(arr, k);
        // int len = betterForceApproach(arr, k);
        // int len = optimalApproach(arr, k);
        System.out.println("The length of the longest subarray is: " + len);
    }
}
