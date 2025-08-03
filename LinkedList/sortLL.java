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

public class sortLL {
    
    // ----------------------- FIRST APPROACH(BURTEFORCE) -----------------------

    private static Node sortElements(Node head){
        Node temp = head;
        int cnt0 = 0, cnt1 = 0, cnt2 = 0;
        
        // count no of 0's 1's 2's
        while (temp != null) {
            if (temp.data == 0) {
                cnt0+=1;
            }
            else if (temp.data == 1) {
                cnt1+=1;
            }
            else{
                cnt2+=1;
            }
            temp = temp.next;
        }

        temp = head;
        // exchange node data with 0, 1, 2
        while (temp != null) {
            if (cnt0 != 0) {
                temp.data = 0;
                cnt0-=1;
                temp = temp.next;
            }
            else if (cnt1 != 0 ) {
                temp.data = 1;
                cnt1-=1;
                temp = temp.next;
            }
            else if (cnt2 != 0) {
                temp.data = 2;
                cnt2-=1;
                temp = temp.next;
            } 
        }
        
        return head;
    }

    // -------------------------------- SECOND APPROACH ----------------------------------------
    private static Node sortElementsInLL(Node head){
        if (head == null || head.next == null) {
            return head;
        }
        Node temp = head;
        Node zeroHead = new Node(-1);
        Node zero = zeroHead;
        Node oneHead = new Node(-1);
        Node one = oneHead;
        Node twoHead = new Node(-1);
        Node two = twoHead;
        while (temp != null) {
            if (temp.data == 0) {
                zero.next = temp;
                zero = temp;
            }
            else if (temp.data == 1) {
                one.next = temp;
                one = temp;
            }
            else{
                two.next = temp;
                two = temp;
            }
            temp = temp.next; 
        }
        zero.next = (oneHead.next != null) ? oneHead.next:twoHead.next;
        one.next = twoHead.next;
        two.next = null;
        Node newHead = zeroHead.next;
        return newHead;
    }

    private static void printList(Node head){
        Node temp = head;
        while (temp!=null) {
            System.out.print(temp.data);
            temp = temp.next;
        }
    }
    public static void main(String[] args) {
        int[] arr = {1,0,1,1,2};
        Node head = new Node(arr[0]);
        head.next = new Node(arr[1]);
        head.next.next = new Node(arr[2]);
        head.next.next.next = new Node(arr[3]);
        head.next.next.next.next = new Node(arr[4]);

        head = sortElementsInLL(head);

        printList(head);
    }
}
