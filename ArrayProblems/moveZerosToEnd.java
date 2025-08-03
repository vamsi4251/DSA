import java.util.ArrayList;
import java.util.List;

public class moveZerosToEnd {

    // TC ---> O(2N)  N = no of elements or length of array
    // SC ---> O(X)   X = size of temp varible
    private static int[] bruteForceApproach(int arr[]){
        List<Integer> temp = new ArrayList<>();
        
        // step -1 ---> adding non-zeros to another list
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                temp.add(arr[i]);
            }
        }

        // step -2 ---> changing original array with non-zero numbers
        for (int i = 0; i < temp.size(); i++) {
            arr[i] = temp.get(i);
        }

        // step -3 ---> adding zeros at end of the array
        for (int i = temp.size(); i < arr.length; i++) {
            arr[i] = 0;
        }

        return arr;
    }


    /// TC ---> O(N)  N = no of elements or length of array
    // SC ---> O(1)   
    private static int[] optimalApproach(int[] arr){
        int j = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 0) {
                j = i;
                break;
            }
        }

        if (j == -1) {
            return arr;
        }

        for (int i = j + 1; i < arr.length; i++) {
            if (arr[i] != 0) {
                // swap arr[i] and aarr[j]
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                j++;
            }
        }
        return arr;
    }  
    public static void main(String[] args) {
        int arr[] = {1,0,2,3,2,0,0,4,5,1};
        // int[] result =  bruteForceApproach(arr);
        int[] result = optimalApproach(arr);
        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i] + " ");
        }
    }
}
