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

public class reverseLL {

    // ----------------------- FIRST APPROACH(BURTE FORCE) -----------------------
    // TC ---> O(2n)   SC ---> O(n)
    private static Node reverse(Node head){
        Stack<Integer> s = new Stack<>();
        Node temp = head;
        // adding values into the stack
        while (temp!=null) {
            s.push(temp.data);
            temp = temp.next;
        }
        temp = head;
        // changing values of each node
        while (temp != null) {
            temp.data = s.pop();
            temp = temp.next;
        }

        return head;
    }

    // --------------------------------- SECOND APPROACH(OPTIMAL) ----------------------------------
    // TC --> O(n)   SC --->O(1)
    private static Node reversell(Node head){
        Node temp = head;
        Node prev = null;
        Node front = temp;

        while (temp != null) {
            front = temp.next;
            temp.next = prev;
            prev = temp;
            temp = front;
        }

        return prev;
    }

    //----------------------------- THIRD APPROACH(RECURSIVE) ------------------------
    // TC --> O[N]  SC ---> O(N)
    private static Node reverseLLRecursive(Node head){
        if (head == null || head.next == null) {
            return head;
        }
        Node newHead = reverseLLRecursive(head.next);
        Node front = head.next;
        front.next = head;
        head.next = null;

        return newHead;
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
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);

        head = reverseLLRecursive(head);
        printLL(head);
    }
}
