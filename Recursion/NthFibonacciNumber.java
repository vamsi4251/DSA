import java.util.Scanner;


//Multiple Recursion calls
public class NthFibonacciNumber {

    static int digit(int n){
        if(n<=1){
            return n;
        }
        // return digit(n-1)+digit(n-2);
        int last = digit(n-1);
        int slast = digit(n-2);
        return last + slast;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(digit(n));
        sc.close();
    }
}
