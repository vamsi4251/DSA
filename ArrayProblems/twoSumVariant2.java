import java.sql.Time;
import java.util.Arrays;

public class twoSumVariant2 {
    // TC ---> O(N*N)
    // SC ---> O(1)
    private static String bruteForceApproach(int[] arr, int target){
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == target) return "YES";
            }
        }
        return "NO";
    }

    // Time Complexity: O(N) + O(N*logN), where N = size of the array.
    //                  The loop will run at most N times. And sorting the array will take N*logN time complexity.

    // Space Complexity: O(1) as we are not using any extra space.
    public static String optimalApproach(int []arr, int target) {
        Arrays.sort(arr);
        int left = 0, right = arr.length - 1;
        while (left < right) {
            int sum = arr[left] + arr[right];
            if (sum == target) {
                return "YES";
            } else if (sum < target) left++;
            else right--;
        }
        return "NO";
    }
    public static void main(String[] args) {
        int[] arr = {2, 6, 5, 8, 11};
        int target = 14;
        // String ans = bruteForceApproach(arr, target);
        String ans = optimalApproach(arr, target);
        System.out.println(ans);
    }
}