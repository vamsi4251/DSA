public class numberThatAppearsOnce {

    // TC ---> O(N*N)
    // SC ---> O(1)
    private static int bruteForceApproach(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            int num = arr[i];
            int cnt = 0;
            for (int j = 0; j < arr.length; j++) {
                if (arr[j] == num) {
                    cnt+=1;
                }
            }
            if (cnt == 1) {
                return num;
            }
        }
        return -1;
    }

    // TC ---> O(N)+O(N)+O(N)
    // SC ---> O(maxElement + 1)
    private static int betterApproach1(int[] arr){
        // Find the maximum element:
        int max = arr[0];
        for (int i = 0; i < arr.length; i++) {
            max = Math.max(max, arr[i]);
        }

        // Declare hash array of size maxi+1
        int[] hash = new int[max+1];
        // hash the given array:
        for (int i = 0; i < arr.length; i++) {
            hash[arr[i]]+=1;
        }
        for (int i = 0; i < hash.length; i++) {
            if (hash[arr[i]] == 1) {
                return arr[i];
            }
        }
        return -1;

    }
    public static void main(String[] args) {
        int[] arr = {4, 1, 2, 1, 2};
        // int ans = bruteForceApproach(arr);
        int ans = betterApproach1(arr);
        System.out.println("The single element is: " + ans);
    }
}
