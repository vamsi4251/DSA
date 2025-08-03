import java.sql.Time;
import java.util.ArrayList;

public class LeadersinAnArray {



    // TC --->O(N^2) { Since there are nested loops being used, at the worst case n^2 time would be consumed }.
    // SC --->O(N) { There is no extra space being used in this approach. But, a O(N) of space for ans array will be used in the worst case }.
    private static ArrayList<Integer> bruteForceApproach(int[] arr){
        ArrayList<Integer> ans= new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            boolean leader = true;
            //Checking whether arr[i] is greater than all 
            //the elements in its right side
            for (int j = i+1; j < arr.length; j++) {
                if (arr[j] > arr[i]) {
                    // If any element found is greater than current leader
                    // curr element is not the leader.
                    leader = false;
                    break;
                }
            }
            if (leader) {
                ans.add(arr[i]);
            }
        }
        return ans;
    }

    // TC ---> O(N) { Since the array is traversed single time back to front, it will consume O(N) of time where N = size of the array }.
    // SC ---> O(N) { There is no extra space being used in this approach. But, a O(N) of space for ans array will be used in the worst case }.
    private static ArrayList<Integer> optimalApproach(int[] arr, int n){
        ArrayList<Integer> ans= new ArrayList<>();
        // Last element of an array is always a leader,
        // push into ans array.
        int max = arr[n - 1];
        ans.add(arr[n-1]);
        // Start checking from the end whether a number is greater
        // than max no. from right, hence leader.
        for (int i = n - 2; i >= 0 ; i--) {
            if (arr[i] > max) {
                ans.add(arr[i]);
                max = arr[i];
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int arr[]=  {10, 22, 12, 3, 0, 6};
        int n = arr.length;
        // ArrayList<Integer> ans= bruteForceApproach(arr);
        ArrayList<Integer> ans= optimalApproach(arr,n);
        for (int i = 0; i < ans.size(); i++) {
            System.out.print(ans.get(i)+" ");
        }

    }
}
