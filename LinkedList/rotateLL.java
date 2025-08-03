
//   1 --> 2 --> 3 --> 4 --> 5    k=2

//   5 --> 1 --> 2 --> 3 --> 4    -----> k = 1

//   4 --> 5 --> 1 --> 2 --> 3    -----> k = 2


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




public class rotateLL {

    // TC ---> O(2N)  SC ---> O(1)
    private static Node findKthNode(Node temp, int k){
        int cnt = 1;
        while (temp != null) {
            if (cnt == k) {
                return temp;
            }
            cnt+=1;
            temp = temp.next;
        }
        return temp;
    }

    private static Node rotate(Node head, int k){
        if (head == null || k == 0) {
            return head;
        }
        Node tail = head;
        int len = 1;
        while (tail.next != null) {
            len+=1;
            tail = tail.next;
        }
        if (k%len == 0) {
            return head;
        }

        k = k%len;

        // attach tail to head
        tail.next = head;
        Node newLastNode = findKthNode(head, len - k);
        head = newLastNode.next;
        newLastNode.next = null;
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
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);

        head = rotate(head,3);
        printLL(head);
    }

}
