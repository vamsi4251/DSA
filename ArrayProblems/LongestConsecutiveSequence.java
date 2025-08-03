import java.util.Arrays;

public class LongestConsecutiveSequence {

    public static boolean linearSearch(int []a, int num) {
        int n = a.length; //size of array
        for (int i = 0; i < n; i++) {
            if (a[i] == num)
                return true;
        }
        return false;
    }

    // TC ---> O(N*N)
    // SC ---> O(1)
    private static int bruteForceApproach(int[] arr){
        int longest = 1;
        //pick a element and search for its
        //consecutive numbers:
        for (int i = 0; i < arr.length; i++) {
            int x = arr[i];
            int cnt = 1;
            //search for consecutive number using linear search:
            while (linearSearch(arr, x + 1) == true) {
                x+=1;
                cnt+=1;
            }
            longest = Math.max(longest,cnt);
        }
        return longest;
    } 

    // TC ---> O(NlogN) + O(N)
    // SC --->O(1)
    private static int betterApproach(int[] arr){
        int n = arr.length;
        if (n == 0) return 0;

        //sort the array:
        Arrays.sort(arr);
        int lastSmaller = Integer.MIN_VALUE;
        int cnt = 0;
        int longest = 1;

        //find longest sequence:
        for (int i = 0; i < n; i++) {
            if (arr[i] - 1 == lastSmaller) {
                //a[i] is the next element of the
                //current sequence.
                cnt += 1;
                lastSmaller = arr[i];
            } else if (arr[i] != lastSmaller) {
                cnt = 1;
                lastSmaller = arr[i];
            }
            longest = Math.max(longest, cnt);
        }
        return longest;

    }
    public static void main(String[] args) {
        int[] arr = {100, 200, 1, 2, 3, 4};
        // int ans = bruteForceApproach(arr);
        int ans = betterApproach(arr);
        System.out.println("The longest consecutive sequence is " + ans);
    }
}
