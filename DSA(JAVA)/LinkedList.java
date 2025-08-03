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


public class LinkedList {

    private static Node convertArrToLL(int[] arr){
        Node head = new Node(arr[0]);
        Node mover = head;
        for (int i = 1; i < arr.length; i++) {
            Node temp = new Node(arr[i]);
            mover.next = temp;
            mover = temp;
        }
        return head;
    }

    private static void printLinkedList(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }

    private static int lengthOfLL(Node head){
        int count = 0;
        Node temp = head;
        while (temp!=null) {
            count+=1;
            temp = temp.next;
        }
        return count;
    }

    private static int checkElement(Node head, int value){
        Node temp = head;
        while (temp!=null) {
            if (temp.data == value) {
                return 1;
            }
            temp = temp.next;
        }
        return 0;
    }

    private static Node removeHead(Node head){
        if (head == null) {
            return head;
        }
        head = head.next;
        return head;
    }

    private static Node removeTail(Node head){
        Node temp = head;
        if (head == null || head.next == null) {
            return null;
        }
        while (temp.next.next != null) {
            temp = temp.next;
        }
        temp.next = null;
        return head;
    }

    private static Node removeKthElement(Node head, int k){
        if (head == null) {
            return head;
        }
        if (k == 1) {
            Node temp = head;
            head = head.next;
            return head;
        }
        int cnt = 0;
        Node temp = head;
        Node prev = null;
        while (temp!=null) {
            cnt+=1;
            if (cnt == k) {
                prev.next = prev.next.next;
                break;
            }
            prev = temp;
            temp = temp.next;
        }
        return head;
    }

    private static Node removeElement(Node head, int val){
        if (head == null) {
            return head;
        }
        if (head.data == val) {
            Node temp = head;
            head = head.next;
            return head;
        }
        Node temp = head;
        Node prev = null;
        while (temp!=null) {
            if (temp.data == val) {
                prev.next = prev.next.next;
                break;
            }
            prev = temp;
            temp = temp.next;
        }
        return head;
    }

    private static Node insertHead(Node head, int val){
        return new Node(val,head);
    }

    private static Node insertEnd(Node head, int val){
        Node temp = head;
        if (head == null) {
            return new Node(val,head);
        }
        while (temp.next != null) {
            temp = temp.next;
        }
        Node newNode = new Node(val);
        temp.next = newNode;
        return head;
    }

    private static Node insertKthPosition(Node head, int val, int pos){
        if (head == null) {
            return new Node(val);
        }
        if (pos == 1) {
            Node temp = new Node(val, head);
            return temp;
        }
        int cnt = 0;
        Node temp = head;
        while (temp != null) {
            cnt+=1;
            if (cnt == pos-1) {
                Node newNode = new Node(val);
                newNode.next = temp.next;
                temp.next = newNode;
                break;
            }
            temp = temp.next;
        }
        return head;
    }
    public static void main(String[] args) {
        int[] arr = {2, 5, 6, 8};
        Node head = convertArrToLL(arr);
    
        head = insertKthPosition(head,100,1);
        printLinkedList(head);
    }
}
