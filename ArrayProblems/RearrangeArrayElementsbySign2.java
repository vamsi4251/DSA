import java.util.ArrayList;

public class RearrangeArrayElementsbySign2 {
    // TC ---> O(N+N)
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
        if (pos.size() > neg.size()) {
            for (int i = 0; i < neg.size(); i++) {
                arr[2*i] = pos.get(i);
                arr[2*i+1] = neg.get(i);
            }
            int index = neg.size()*2;
            for (int i = neg.size(); i < pos.size(); i++) {
                arr[index] = pos.get(i);
                index++;
            }
        }else{
            for (int i = 0; i < pos.size(); i++) {
                arr[2*i] = pos.get(i);
                arr[2*i+1] = neg.get(i);
            }
            int index = pos.size()*2;
            for (int i = pos.size(); i < neg.size(); i++) {
                arr[index] = neg.get(i);
                index++;
            }
        }
        return arr;

    } 
    public static void main(String[] args) {
        // Array Initialisation.
        int arr[]= {1,2,-4,-5,2,3};
        int[] ans= bruteForceApproach(arr);
        for (int i = 0; i < ans.length; i++) {
            System.out.print(ans[i]+" ");
        }

    }
}
