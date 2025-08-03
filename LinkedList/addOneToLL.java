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

public class addOneToLL {

    // ------------------------------- FIRST APPROCH(BURTE FORCE) ----------------------------
    // TC ---> O(3N)  SC ---> O(N)

    // Step-1 ---> reverse the linked list
    // Step-2 ---> add 1 
    // Step-3 ---> again reverse the linked list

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
    private static Node addToLL(Node head){
        head = reversell(head);
        Node temp = head;
        int carry = 1;
        while (temp != null) {
            temp.data = temp.data + carry;
            if (temp.data < 10) {
                carry = 0;
                break;
            }
            else{
                temp.data = 0;
                carry = 1;
            }
            temp = temp.next;
        }
        if (carry == 1) {
            Node newNode = new Node(1);
            head = reversell(head);
            newNode.next = head;
            return newNode;
        }
        head = reversell(head);
        return head;
    }


    // ---------------------------------- SECOND APPROACH(RECURSIVE) ------------------------------------

    private static int carryHelper(Node temp){
        if (temp == null) {
            return 1;
        }
        int carry = carryHelper(temp.next);
        temp.data+=carry;
        if (temp.data < 10) {
            return 0;
        }
        else{
            temp.data = 0;
            return 1;
        }
    }

    private static Node addition(Node head){
        int carry = carryHelper(head);
        if (carry == 1) {
            Node newNode = new Node(carry);
            newNode.next = head;
            head = newNode;
        }
        return head;
    }

    private static void printLL(Node head){
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data);
            temp =  temp.next;
        }
    }
    public static void main(String[] args) {
        Node head = new Node(9);
        head.next = new Node(9);
        head.next.next = new Node(9);
        // head.next.next.next = new Node(2);
        // head.next.next.next.next = new Node(1);

        head = addition(head);
        printLL(head);
    }
}
