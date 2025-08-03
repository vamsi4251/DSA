import java.util.Scanner;

public class characterHashing {
    
    private static void characterCount(char c, String s) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == c) {
                count += 1;
            }
        }
        System.out.println(c + ":" + count);
    }

    private static void characterCountUsingHashing(char c, String s) {
        int[] hash = new int[256];
        for (int i = 0; i < s.length(); i++) {
            hash[s.charAt(i)] += 1;
        }
        System.out.println(c+":"+hash[c]);
    }
    



    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string:");
        String s = sc.nextLine();
        System.out.println("Enter the number of queries:");
        int q = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter the characters to query:");
        for (int i = 0; i < q; i++) {
            char c = sc.nextLine().charAt(0);
            // characterCount(c, s);
            characterCountUsingHashing(c, s);
        }
        sc.close();
    }
}
