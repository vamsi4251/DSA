import java.util.Scanner;

public class sumOfNumbers {

    // Parameterised Way
    /*
    static void printSum(int n, int sum){
        if(n<1){
            System.out.println(sum);
            return;
        }
        printSum(n-1, sum+n);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        printSum(n,0);
    }

     */

    // Functional Way
    static int printSum(int n){
        if(n==0){
            return 0;
        }
        return n + printSum(n-1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(printSum(n));
        sc.close();
    }
}
