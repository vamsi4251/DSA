import java.util.Scanner;

public class numberHashing {
    //  Given an array of integers: [1, 2, 1, 3, 2] and we are given some queries: [1, 3, 4, 2, 10]. 
    //  For each query, we need to find out how many times the number appears in the array. 
    //  For example, if the query is 1 our answer would be 2, and if the query is 4 the answer will be 0. 
    
    // Brute Force approach for array hashing
    // time complexity -->  O(N) 
    private static void numberCount(int num, int[] arr) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (num == arr[i]) {
                count+=1;
            }
        }
        System.out.println(num+":"+count);
    }

    private static void numberCountUsingHashing(int num, int[] arr) {
        int[] hash = new int[13];
        for (int i = 0; i < arr.length; i++) {
            hash[arr[i]] += 1;
        }
        System.out.println(num+":"+hash[num]);
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int q = sc.nextInt();
        for (int i = 0; i < q; i++) {
            int num = sc.nextInt();
            // numberCount(num,arr);
            numberCountUsingHashing(num,arr);

        }
            
    }
}

