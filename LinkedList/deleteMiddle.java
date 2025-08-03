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
public class deleteMiddle {

    // -------------------- FIRST APPROACH (BURET FORCE) ----------------------
    // TC ---> O(N+N/2)   SC ---> O(1)
    private static Node deleteMiddleLL(Node head){
        Node temp = head;
        int cnt = 0;
        while (temp != null) {
            cnt+=1;
            temp = temp.next;
        }
        temp = head;
        int middleNode = (cnt/2);
        while (temp != null) {
            middleNode-=1;
            if (middleNode == 0) {
                break;
            }
            temp = temp.next;
        }
        temp.next = temp.next.next;
        return head;
    }

    // ----------------------------------------- SECOND APPROACH -----------------------------

    private static Node deleteMiddle(Node head){
        Node slow = head;
        Node fast = head;
        fast = fast.next.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        slow.next = slow.next.next;
        return head;
    }

    private static void printLL(Node head){
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data);
            temp = temp.next;
        }
    }
    public static void main(String[] args) {
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);

        // head = deleteMiddleLL(head);
        // printLL(head);
        head = deleteMiddle(head);
        printLL(head);
    }
}
