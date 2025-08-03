import java.util.Scanner;

public class patterns {

    private static void pattern1(int n) {

        //   * * * * *
        //   * * * * *
        //   * * * * *
        //   * * * * *
        //   * * * * *

        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    
    private static void pattern2(int n) {

        //   * 
        //   * * 
        //   * * * 
        //   * * * *
        //   * * * * *

        for(int i=0;i<n;i++){
            for(int j=0;j<=i;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    private static void pattern3(int n) {

        //   1
        //   1 2 
        //   1 2 3 
        //   1 2 3 4
        //   1 2 3 4 5

        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }

    private static void pattern4(int n) {

        //   1
        //   2 2 
        //   3 3 3 
        //   4 4 4 4
        //   5 5 5 5 5

        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(i+" ");
            }
            System.out.println();
        }
    }

    private static void pattern5(int n) {

        //   * * * * *
        //   * * * *
        //   * * * 
        //   * * 
        //   * 

        for(int i=1;i<=n;i++){
            for(int j=0;j<n-i+1;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    private static void pattern6(int n) {

        //   1 2 3 4 5
        //   1 2 3 4
        //   1 2 3 
        //   1 2 
        //   1

        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i+1;j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }

    private static void pattern7(int n) {

        //                                 [space, star, space] n = 5
        //
        //              *                     [4,1,4]           spaces = n-i-1
        //            * * *                   [3,3,3]           stars  = 2*i+1 
        //          * * * * *                 [2,5,2]
        //        * * * * * * *               [1,7,1]
        //      * * * * * * * * *             [0,9,0]

        for(int i=0;i<n;i++){
            
            //space
            for (int j = 0; j < n-i-1; j++) {
                System.out.print("  ");
            }
            //star
            for (int j = 0; j < 2*i+1; j++) {
                System.out.print("* ");
            }
            //space

            for (int j = 0; j < n-i-1; j++) {
                System.out.print("  ");
            }
            System.out.println();
        }
        
    }

    private static void pattern8(int n) {

        //                                 [space, star, space] n = 5
        //
        //       * * * * * * * * *         [0,9,0]           spaces = i
        //         * * * * * * *           [1,7,1]           stars  = 2*(n-i)-1
        //           * * * * *             [2,5,2]
        //             * * *               [3,3,3]
        //               *                 [4,1,4]

        for(int i=0;i<n;i++){
            
            //space
            for (int j = 0; j < i; j++) {
                System.out.print("  ");
            }
            //star
            for (int j = 0; j < 2*(n-i)-1; j++) {
                System.out.print("* ");
            }
            //space

            for (int j = 0; j < i; j++) {
                System.out.print("  ");
            }
            System.out.println();
        }
        
    }

    private static void pattern9(int n) {

        //                                 [space, star, space] n = 5
        //
        //              *                     [4,1,4]           spaces = n-i-1
        //            * * *                   [3,3,3]           stars  = 2*i+1 
        //          * * * * *                 [2,5,2]
        //        * * * * * * *               [1,7,1]
        //      * * * * * * * * *             [0,9,0]
        //      * * * * * * * * *             [0,9,0]           spaces = i
        //        * * * * * * *               [1,7,1]           stars  = 2*(n-i)-1
        //          * * * * *                 [2,5,2]
        //            * * *                   [3,3,3]
        //              *                     [4,1,4]

            pattern7(n);
            pattern8(n);
    }

    private static void pattern10(int n) {

            //   *
            //   * *
            //   * * *
            //   * * * *
            //   * * * * *
            //   * * * *
            //   * * *
            //   * *
            //   *

            for (int i = 1; i <= 2*n-1; i++) {
                int stars = i;
                if (i > n) {
                    stars = 2*n-i;
                }
                for (int j = 1; j <= stars; j++) {
                    if (j<=i) {
                        System.out.print("* ");
                    }
                }
                System.out.println();
            }
    }

    private static void pattern11(int n) {

        //  1
        //  0 1
        //  1 0 1
        //  0 1 0 1
        //  1 0 1 0 1

        for (int i = 0; i < n; i++) {
            int start;
            if (i % 2 == 0) {
                start = 1;
            }
            else{
                start = 0;
            }
            for (int j = 0; j <= i; j++) {
                System.out.print(start);
                start = 1 - start;
            }
            System.out.println();
        }
    }

    private static void pattern12(int n) {

        //                       [number,space,number]     
        //
        //  1             1     [1,6,1]
        //  1 2         2 1     [2,4,2]
        //  1 2 3     3 2 1     [3,2,3]
        //  1 2 3 4 4 3 2 1     [4,0,4]

        for (int i = 1; i <= n; i++) {
            int space = 2*(n-i);
            // number
            for (int j = 1; j <= i ; j++) {
                System.out.print(j);
            }
            // space
            for (int j = 1; j <= space ; j++) {
                System.out.print(" ");
            }
            // number
            for (int j = i; j >= 1 ; j--) {
                System.out.print(j);
            }
            System.out.println();
        }
    }

    private static void pattern13(int n) {

        // 1
        // 2 3
        // 4 5 6
        // 7 8 9 10
        int num = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(num);
                num+=1;
            }
            System.out.println();
        }
    }

    private static void pattern14(int n) {

        // A
        // AB
        // ABC
        // ABCD
        // ABCDE
        for (int i = 0; i < n; i++) {
            for (char j = (char)('A'); j <= 'A'+i; j++) {
                System.out.print((char)(j));
            }
            System.out.println();
        }
    }

    private static void pattern15(int n) {

        // ABCDE
        // ABCD
        // ABC
        // AB
        // A
        for (int i = 1; i <= n; i++) {
            for (int j = 65; j <= 65+(n-i)  ; j++) {
                System.out.print((char)(j));
            }
            System.out.println();
        }
    }

    private static void pattern16(int n) {

        // A
        // BB
        // CCC
        // DDDD
        // EEEEE
        int ch = 65;
        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print((char)(ch));
            }
            ch+=1;
            System.out.println();
        }
    }

    private static void pattern17(int n) {

        //                                 [space, character, space] n = 5
        //
        //              A                     [4,1,4]           spaces = n-i-1
        //            A B A                   [3,3,3]           stars  = 2*i+1 
        //          A B C B A                 [2,5,2]
        //        A B C D C B A               [1,7,1]
        //      A B C D E D C B A             [0,9,0]

        for(int i=0;i<n;i++){
            
            //space
            for (int j = 0; j < n-i-1; j++) {
                System.out.print("  ");
            }
            //character
            int ch = 65; // ASCII value of 'A'
            for (int j = 0; j < 2 * i + 1; j++) {
                System.out.print((char) (ch) + " ");
                if (j < i) {
                    ch++; // Increment character for the first half
                } else {
                    ch--; // Decrement character for the second half
                }
            }
            //space

            for (int j = 0; j < n-i-1; j++) {
                System.out.print("  ");
            }
            System.out.println();
        }
        
    }

    private static void pattern18(int n) {

        // E
        // DE
        // CDE
        // BCDE
        // ABCDE
        
        for (int i = 0; i < n; i++) {
            for (char ch = (char) ('E' - i); ch <= 'E'; ch++) {
                System.out.print(ch);
            }
            System.out.println();
        }
    }
    
    private static void pattern19(int n) {

        //                           [stars, spaces, stars] --> First half
        //  * * * * * * * * * *      [5,0,5]      j starts from 0                       
        //  * * * *     * * * *      [4,2,4]      stars = n-i
        //  * * *         * * *      [3,4,3]      spaces= i+2
        //  * *             * *      [2,6,2]
        //  *                 *      [1,8,1]
        //                           [Stars, spaces, Stars]  --> Second half
        //  *                 *      [1,8,1]      j starts from 1
        //  * *             * *      [2,6,2]      stars = i
        //  * * *         * * *      [3,4,3]      space = 
        //  * * * *     * * * *      [4,2,4]
        //  * * * * * * * * * *      [5,0,5]
        int initialSpace = 0;
        for (int i = 0; i < n; i++) {
            // stars
            for (int j = 0; j < n-i; j++) {
                System.out.print("* ");
            }
            // spaces
            for (int j = 0; j < initialSpace; j++) {
                System.out.print("  ");
            }
            // stars
            for (int j = 0; j < n-i; j++) {
                System.out.print("* ");
            }
            initialSpace+=2;
            System.out.println();
        }

        int initS = 2*n-2;
        for (int i = 0; i < n; i++) {
            // stars
            for (int j = 0; j <= i; j++) {
                System.out.print("* ");
            }
            // spaces
            for (int j = 0; j < initS; j++) {
                System.out.print("  ");
            }
            // stars
            for (int j = 0; j <= i; j++) {
                System.out.print("* ");
            }
            initS-=2;
            System.out.println();
        }
    }

    private static void pattern20(int n){
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i==0 || j==0 || i==n-1 || j==n-1) {
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    
    private static void pattern21(int n){
        for (int i = 0; i < 2*n-1; i++) {
            for (int j = 0; j < 2*n-1; j++) {
                int top = i;
                int left = j;
                int right = (2*n-2)-j;
                int down = (2*n-2)-i;
                System.out.print(n-Math.min(Math.min(top, down), Math.min(left, right)));
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int n;
        Scanner sc = new Scanner(System.in);
        // n = sc.nextInt();
        pattern20(5);
    }
        
}