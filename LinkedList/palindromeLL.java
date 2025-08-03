import java.util.Stack;

class Node{
    int data;
    Node next;

    Node(int data, Node next){
        this.data = data;
        this.next = next;
    }

    Node(int data){
        this.data = data;
        this.next = null;
    }
}




public class palindromeLL {

    // ------------------- FIRST APPROACH(BURTE FORCE) ---------------------
    // TC  ---> O(2N)  SC ---> O(N)
    private static boolean palindrome(Node head){
        Stack<Integer> s = new Stack<>();
        Node temp = head;
        while (temp != null) {
            s.push(temp.data);
            temp = temp.next;
        }
        temp = head;
        while (temp != null) {
            if (temp.data != s.peek()) {
                return false;
            }
            temp = temp.next;
            s.pop();
        }
        return true;
    }

    private static void printLL(Node head){
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data);
            temp =  temp.next;
        }
    }
    public static void main(String[] args) {
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(2);
        head.next.next.next.next = new Node(1);

        boolean res = palindrome(head);
        System.out.println(res);
    }
}
