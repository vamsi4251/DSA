
//  Find the Majority Element that occurs more than N/2 times

public class MajorityElement {

    // TC ---> O(N*N)
    // SC ---> O(1)
    private static int bruteForceApproach(int[] arr){
        int n = arr.length;
        for (int i = 0; i < arr.length; i++) {
            int cnt = 0;
            for (int j = 0; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    cnt+=1;
                }
            }
            if (cnt > (n / 2)) {
                return arr[i];
            }
        }
        return -1;
    }

    // TC ---> O(2N)
    // SC ---> O(1)
    // Moore’s Voting Algorithm:
    private static int optimalApproach(int[] arr){
        int cnt = 0;
        int ele = 0;
         //applying the algorithm:
        for (int i = 0; i < arr.length; i++) {
            if (cnt == 0) {
                cnt+=1;
                ele = arr[i];
            }else if (arr[i] == ele) {
                cnt+=1;
            }else{
                cnt-=1;
            }
        }
        //checking if the stored element
        // is the majority element:
        int cnt1 = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == ele) cnt1++;
        }

        if (cnt1 > (arr.length / 2)) return ele;
        return -1;

    }
    public static void main(String[] args) {
        int[] arr = {2, 2, 1, 1, 1, 2, 2};
        // int ans = bruteForceApproach(arr);
        int ans = optimalApproach(arr);
        System.out.println("The majority element is: " + ans);
    }
}
