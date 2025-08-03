/*/

Print all sub sequence of an array whose sum is equal to k
    Input:

    arr = [1,2,1] k=2

    output :
    
    [1,1]
    [2]
*/

import java.util.ArrayList;
import java.util.List;

public class subSequence1 {

    static void printSubsequences(int index, List<Integer> ds, int s, int sum, int[] arr, int n) {
        if (index >= n) {
            if (s == sum) {
                for (int it : ds) {
                    System.out.print(it + " ");
                }
                System.out.println();
            }
            return;
        }

        // Pick the current element
        ds.add(arr[index]);
        s += arr[index];
        printSubsequences(index + 1, ds, s, sum, arr, n);

        // Backtrack and remove the current element
        ds.remove(ds.size() - 1);
        s -= arr[index];

        // Not pick the current element
        printSubsequences(index + 1, ds, s, sum, arr, n);
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 1};
        int n = arr.length;
        int sum = 2;
        List<Integer> ds = new ArrayList<>();
        printSubsequences(0, ds, 0, sum, arr, n);
    }
}

