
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


public class reverseNodeByKgroup {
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

    private static Node getKthNnode(Node temp, int k){
        k-=1;
        while (temp != null && k > 0) {
            k-=1;
            temp = temp.next;
        }
        return temp;
    }

    private static Node kReverse(Node head){
        Node temp = head;
        Node prevNode = null;
        while (temp != null) {
            Node kthNode = getKthNnode(temp, 3);
            if (kthNode == null) {
                if (prevNode != null) {
                    prevNode.next = temp;
                }
                break;
            }
            Node nextNode = kthNode.next;
            kthNode.next = null;
            reversell(temp);
            if (temp == head) {
                head = kthNode;
            }
            else{
                prevNode.next = nextNode;
            }
            prevNode = temp;
            temp = nextNode;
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
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);

        head = kReverse(head);
        printLL(head);
    }
}
