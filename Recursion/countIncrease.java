// Print Numbers from 1 to 10 using Recursion

import java.util.Scanner;

class countIncrease{
    
    /*
    static void count(int i,int n){
        if(i>n){
            return;
        }
        System.out.println(i);
        count(i+1,n);
    } 
    
    public static void main(String[] args){
        int n;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter n value");
        n = sc.nextInt();
        count(1,n);

    }

    */


    // BackTracking method
    static void count(int i,int n){
        if(i<1){
            return;
        }
        count(i-1,n);
        System.out.println(i);

    }

    public static void main(String[] args){
        int n;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter n value");
        n = sc.nextInt();
        count(n,n);
        sc.close();
    }

}