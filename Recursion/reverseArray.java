public class reverseArray {

    static int[] swap(int l,int r,int[] arr){
        int temp;
        temp = arr[l];
        arr[l] = arr[r];
        arr[r] = temp;

        return arr;
    }
    static int[] reverse(int l,int r,int[] arr){
        if(l>=r){
            return arr;
        }
        swap(l,r,arr);
        return reverse(l+1, r-1,arr);
    }


    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        reverse(0,arr.length-1,arr);
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
