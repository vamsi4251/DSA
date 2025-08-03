
/*
    Print all sub sequence of an array
    Input:

    arr = [1,2,3]

    output :
    [1, 2, 3]
    [1, 2]
    [1, 3]
    [1]
    [2, 3]
    [2]
    [3]
    []
 */







import java.util.ArrayList;
import java.util.List;

public class subSequence {

    static void subArray(int i,List<Integer> list,int[] arr,int n){
        
        if(i>=n){
            /*
            
            To print like arrays
            System.out.println(list);
            return;

             */
            for (int it : list) {
                System.out.print(it + " ");
            }
            System.out.println();
            return;
        }
        list.add(arr[i]);
        subArray(i+1, list, arr, n);
        list.remove(list.size()-1);
        subArray(i+1, list, arr, n);
    }
    public static void main(String[] args) {
        int[] arr = {1,2,3};
        int n = arr.length;
        List<Integer> list = new ArrayList<Integer>();
        subArray(0,list,arr,n);
    }
}
