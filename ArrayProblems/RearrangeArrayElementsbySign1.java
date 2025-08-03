import java.util.ArrayList;

public class RearrangeArrayElementsbySign1 {

    // TC ---> O(N+N/2)
    // SC ---> O(N)
    private static int[] bruteForceApproach(int[] arr){
        // Define 2 vectors, one for storing positive 
        // and other for negative elements of the array.
        ArrayList<Integer> pos=new ArrayList<>();
        ArrayList<Integer> neg=new ArrayList<>();
        // Segregate the array into positives and negatives.
        for(int i=0;i<arr.length;i++){
            if(arr[i]>0){ 
                pos.add(arr[i]);
            }else{ 
                neg.add(arr[i]);
            }
        }
        // Positives on even indices, negatives on odd.
        for(int i=0;i<arr.length/2;i++){
            arr[2*i] = pos.get(i);
            arr[2*i+1] = neg.get(i);
        }
        return arr;

    } 

    // private static int[] optimalApproach(int[] arr){
        
    // }
    public static void main(String[] args) {
         // Array Initialisation.
        int arr[]= {1,2,-4,-5};
        int[] ans= bruteForceApproach(arr);
        // int[] ans= optimalApproach(arr);

        for (int i = 0; i < ans.length; i++) {
            System.out.print(ans[i]+" ");
        }

    }
}
