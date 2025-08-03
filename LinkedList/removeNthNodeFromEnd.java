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

public class removeNthNodeFromEnd {

    // -------------------------------- FIRST APPROACH(BRUTE FORCE) ------------------------------------

    // Function to delete the Nth node 
    //from the end of the linked list
    private static Node deleteNode(Node head, int N){
        if (head == null) {
            return null;
        }
        int cnt = 0;
        Node temp = head;
         // Count the number of nodes in the linked list
        while (temp != null) {
            cnt+=1;
            temp = temp.next;
        }
        // If N equals the total number of nodes, delete the head
        if (cnt == N) {
            Node newHead = head.next;
            head = null;
            return newHead;
        }

        // Calculate the position of the node to delete (res)
        int res = cnt - N;
        temp = head;
        while (temp != null) {
            res-=1;
            if (res == 0) {
                break;
            }
            temp = temp.next;
        }
        Node deletedNode = temp.next;
        temp.next = temp.next.next;
        deletedNode = null;

        
        return head;
    }
    // -------------------------------------------- SECOND APPROACH ----------------------------------------

    private static Node deleteNthNode(Node head, int N){
        Node fast = head;
        // Move the fastp pointer N nodes ahead
        for (int i = 0; i < N; i++) {
            fast = fast.next;
        }
        // If fast becomes null, the Nth node from the end is the head
        if (fast == null){
            return head.next;
        }
        Node slow = head;
        // Move both pointers until fast reaches the end
        while (fast.next != null) {
            fast = fast.next;
            slow = slow.next;
        }
        // Delete the Nth node from the end
        Node delNode = slow.next;
        slow.next = slow.next.next;
        delNode = null;
        return head;
    }


    private static void printList(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }


    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int N = 3;
        Node head = new Node(arr[0]);
        head.next = new Node(arr[1]);
        head.next.next = new Node(arr[2]);
        head.next.next.next = new Node(arr[3]);
        head.next.next.next.next = new Node(arr[4]);

        head = deleteNthNode(head,N);
        printList(head);
    }
}
