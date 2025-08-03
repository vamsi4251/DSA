import java.util.Scanner;

public class countReverse {
    /* 
    static void count(int i, int n){
        if(i>n){
            return;
        }
        System.out.println(n);
        count(i, n-1);
    }
    public static void main(String[] args) {
        int n;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter n value");
        n = sc.nextInt();
        count(1,n);
    }

    */

    //Back Tracking method
    static void count(int i, int n){
        if(i>n){
            return;
        }
        count(i+1, n);
        System.out.println(i);
    }
    public static void main(String[] args) {
        int n;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter n value");
        n = sc.nextInt();
        count(1,n);
        sc.close();
    }
}
