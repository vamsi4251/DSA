
//      Input: 1→2→3→4→5→6→Null
//      Output: 2→4→6→1→3→5→Null
//      Explanation:
//      Odd Nodes in LinkedList are 1,3,5 and Even Nodes in LinkedList are 2,4,6 In Modified LinkedList all even Nodes comes before all
//      Odd Nodes. So Modified LinkedList looks like  2→4→6→1→3→5→Null. Order of even and odd Nodes is  maintained in modified LinkedList.

import java.util.ArrayList;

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

public class oddEvenLinkedList {

    // ---------------------------- FIRST APPROACH (BRUTE FORCE APPROACH) ----------------------------


    private static ArrayList<Integer> oddEvenArrangement(Node head){
        ArrayList<Integer> arr = new ArrayList<>();
        Node temp = head;
        
        while (temp != null && temp.next != null) {
            arr.add(temp.data);
            temp = temp.next.next;
        }
        if (temp != null) {
            arr.add(temp.data);
        }

        temp = head.next;
        while (temp != null && temp.next != null) {
            arr.add(temp.data);
            temp = temp.next.next;
        }
        if (temp != null) {
            arr.add(temp.data);
        }
        return arr;
    }
    private static Node updateArrayToNode(Node head, ArrayList<Integer> arr){
        int i = 0;
        Node temp = head;

        while (temp != null) {
            temp.data = arr.get(i);
            i+=1;
            temp = temp.next;
        }
        return head;
    }
    public static void printList(Node head) {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
    }


    //  ---------------------------- SECOND APPROACH  -------------------------------------

    private static Node oddEvenList(Node head){
        if (head == null || head.next == null) {
            return head;
        }

        Node odd = head;
        Node even = head.next;
        Node evenHead = even;

        while (even != null && even.next != null) {
            odd.next = odd.next.next;
            odd = odd.next;
            even.next = even.next.next;
            even = even.next;
        }
        odd.next = evenHead;
        return head;
    }

    private static void printNodeList(Node head) {
            Node current = head;
            while (current != null) {
                System.out.print(current.data + " -> ");
                current = current.next;
            }
            System.out.println("null");
        }
    
    
        public static void main(String[] args) {
            
             // Create linked list: 1 -> 2 -> 3 -> 4 -> 5
            Node head = new Node(1);
            head.next = new Node(2);
            head.next.next = new Node(3);
            head.next.next.next = new Node(4);
            head.next.next.next.next = new Node(5);
            
            // First Approach
            // ArrayList<Integer> result = oddEvenArrangement(head);
            // Node arrangedNodes = updateArrayToNode(head, result);
            // printList(head);
            
            // Second Approach
    
            head = oddEvenList(head);
            printNodeList(head);
    }
}
