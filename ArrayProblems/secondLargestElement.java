public class secondLargestElement {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        
        // --------------------  BETTER --------------------------------
        // TC ---> O(2N)
        
        // int largest = arr[0];
        // for (int i = 0; i < arr.length; i++) {
        //     if (arr[i] > largest) {
        //         largest = arr[i];
        //     }
        // }
        // int secondLargest = -1;
        // for (int i = 0; i < arr.length; i++) {
        //     if (arr[i] > secondLargest && arr[i] != largest) {
        //         secondLargest = arr[i];
        //     }
        // }
        // System.err.println(secondLargest);


        // ----------------------------- OPTIMAL ---------------------
        //  TC ---> O(N)
        int largest = arr[0];
        int secondLargest = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > largest) {
                secondLargest = largest;
                largest = arr[i];
            }
            else if (arr[i] < largest && arr[i] > secondLargest) {
                secondLargest = arr[i];
            }
        }
        System.err.println(secondLargest);
    }
}
