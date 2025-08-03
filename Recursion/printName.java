import java.util.Scanner;

public class printName {

    static void printNames(int i,int n){
        if(i>=n){
            return;
        }
        System.out.println("My Name is Vamsi");
        printNames(i+1,n);
    }
    public static void main(String[] args) {
        int n;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter n value");
        n = sc.nextInt();
        sc.close();
        printNames(1,n);
        sc.close();
    }
}
