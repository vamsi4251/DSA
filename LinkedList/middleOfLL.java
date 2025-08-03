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
public class middleOfLL {

    // ----------------------------- FIRST APPROACH(BURTE FORCE) ---------------------------
    // TC ---> (N+N/2)  SC ---> O(1)
    private static Node middleLL(Node head){
        Node temp = head;
        int cnt = 0;
        while (temp != null) {
            cnt+=1;
            temp = temp.next;
        }
        temp = head;
        int middleNode = (cnt/2)+1;
        while (temp != null) {
            middleNode-=1;
            if (middleNode == 0) {
                break;
            }
            temp = temp.next;
        }
        return temp;
    }


    // -------------------------------- SECOND APPROACH --------------------------------
    // TC ---> O(N/2)   SC ---> O(1)
    private static Node middle(Node head){
        Node slow = head;
        Node fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
    public static void main(String[] args) {
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);

        Node middleElement = middle(head);
        System.out.println(middleElement.data);
    }
}
