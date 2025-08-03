import java.util.Scanner;

public class rotateArray {

    // ------------------ BRUTE FORCE APPROACH ------------------
    // TC ---> O(len+d)  sc ---> O(d)

    private static void rotate(int[] arr, int len, int d){
        d = d % len;
        int[] temp = new int[d];
        for (int i = 0; i < d; i++) {
            temp[i] = arr[i];
        }
        for (int i = d; i < len; i++) {
            arr[i-d] = arr[i];
        }
        for (int i = len - d; i < len; i++) {
            arr[i] = temp[i - (len-d)];
        }
    }

    private static void reverce(int[] arr, int start, int end){
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start+=1;
            end-=1;
        }
    }
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no of rotations : ");
        int d = sc.nextInt();
        
        // -------------- BRUTE FORCE -------------------
        // rotate(arr,arr.length,d);
        // for (int i = 0; i < arr.length; i++) {
        //     System.out.print(arr[i]);
        // }

        // -------------- OPTIMAL ------------------------

        reverce(arr, 0, d-1);
        reverce(arr, d, arr.length-1);
        reverce(arr, 0, arr.length-1);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
        }
        sc.close();
    }
}
