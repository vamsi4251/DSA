import java.util.ArrayList;
import java.util.HashSet;

public class unionOfTwoSortedArrays {

    //  TC --->  O( (m+n)log(m+n) ) . Inserting an element in a set takes logN time, where N is no of elements in the set. 
    //           At max set can store m+n elements {when there are no common elements and elements in arr,arr2 are distntict}. 
    //           So Inserting m+n th element takes log(m+n) time. Upon approximation across inserting all elements in worst, 
    //           it would take O((m+n)log(m+n) time.
    //  SC --->  O(m+n) {If Space of Union ArrayList is considered} 
    //           O(1)   {If Space of union ArrayList is not considered}

    private static ArrayList<Integer> burteForceApproach(int[] arr1, int[] arr2){
        HashSet<Integer> s = new HashSet<>();
        ArrayList<Integer> union = new ArrayList<>();
        for (int i = 0; i < arr1.length; i++) {
            s.add(arr1[i]);
        }
        for (int i = 0; i < arr2.length; i++) {
            s.add(arr2[i]);
        }
        for (int i : s) {
            union.add(i);
        }
        return union;

    }
    // TC --->  O(m+n), Because at max i runs for n times and j runs for m times. 
    //          When there are no common elements in arr1 and arr2 and all elements in arr1, arr2 are distinct. 

    // SC --->  O(m+n) {If Space of Union ArrayList is considered} 
    //          O(1) {If Space of union ArrayList is not considered}
    private static ArrayList<Integer> optimalApproach(int[] arr1, int[] arr2 ){
        int i = 0, j = 0; // pointers
        ArrayList<Integer > Union=new ArrayList<>(); 
        while (i < arr1.length && j < arr2.length) {
            if (arr1[i] <= arr2[j]){ // Case 1 and 2   
                if (Union.size() == 0 || Union.get(Union.size()-1) != arr1[i])
                    Union.add(arr1[i]);
                    i++;
            } else{ // case 3
                if (Union.size() == 0 || Union.get(Union.size()-1) != arr2[j])
                    Union.add(arr2[j]);
                    j++;
            }
        }
        while (i < arr1.length){ // IF any element left in arr1
            if (Union.get(Union.size()-1) != arr1[i])
                Union.add(arr1[i]);
                i++;
        }
        while (j < arr2.length){ // If any elements left in arr2
            if (Union.get(Union.size()-1) != arr2[j])
                Union.add(arr2[j]);
                j++;
        }
        return Union;
    }
    public static void main(String[] args) {
        int[] arr1 = {1,1,2,3,4,5};
        int[] arr2 = {2,3,4,4,5,6};

        // ArrayList<Integer> result = burteForceApproach(arr1,arr2);
        ArrayList<Integer> result = optimalApproach(arr1,arr2);
        for (int val: result)
            System.out.print(val+" ");
        
    }
}
