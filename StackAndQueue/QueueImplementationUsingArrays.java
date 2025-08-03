class Queue {
    int maxSize = 100;
    int[] arr = new int[maxSize];
    int currentSize = 0, start = -1, end = -1;
    void push(int num){
        if (currentSize == maxSize) {
            System.out.println("Queue is full\nExiting...");
            System.exit(1);
        }
        if (end == -1) {
            start = 0;
            end = 0;
        } else {
            end = (end + 1) % maxSize;
        }
        arr[end] = num;
        currentSize+=1;
    }
    int pop() {
        if (start == -1) {
            System.out.println("Queue Empty\nExiting...");
            System.exit(1);
        }
        int popped = arr[start];
        if (currentSize == 1) {
            start = -1;
            end = -1;
        } else
            start = (start + 1) % maxSize;
        currentSize--;
        return popped;
    }
    int top() {
        if (start == -1) {
            System.out.println("Queue is Empty");
            System.exit(1);
        }
        return arr[start];
    }
    int size() {
        return currentSize;
    }

}


public class QueueImplementationUsingArrays {
    public static void main(String[] args) {
        Queue q = new Queue();
        q.push(4);
        q.push(14);
        q.push(24);
        q.push(34);
        System.out.println("The peek of the queue before deleting any element " + q.top());
        System.out.println("The size of the queue before deletion " + q.size());
        System.out.println("The first element to be deleted " + q.pop());
        System.out.println("The peek of the queue after deleting an element " + q.top());
        System.out.println("The size of the queue after deleting an element " + q.size());
    }
}
