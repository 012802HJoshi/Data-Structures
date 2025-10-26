import java.util.NoSuchElementException;

public class BuildLinkedList<T> {

    private Node head;
    private Node tail;
    private int size = 0;

    private class Node {
        private T value;
        private Node next;

        public Node(T value) {
            this.value = value;
        }
    }

    public void addLast(T value) {
        Node n1 = new Node(value);
        if (tail == null) {
            head = tail = n1; // If the list is empty, both head and tail point to the new node.
        } else {
            tail.next = n1; // Link the current tail to the new node
            tail = n1; // Update the tail to the new node.
        }
        size++;
    }

    public void addFirst(T value) {
        Node n1 = new Node(value);
        if (head == null) {
            head = tail = n1; // If the list is empty, both head and tail point to the new node.
        } else {
            n1.next = head; // New node points to the current head.
            head = n1; // Update the head to the new node.
        }
        size++;
    }

    public void removeFirst() {
        if (head == null) { // If the list is empty, do nothing.
            return;
        } else if (head == tail) { // If there's only one element, reset the list.
            head = tail = null;
        } else {
            head = head.next; // Move head to the next node.
        }
        size--;
    }

    public void removeLast() {
        if (head == null) { // Empty list
            throw new NoSuchElementException("List is empty");
        } else if (head == tail) { // Only one element
            head = tail = null;
        } else {
            Node temp = head;
            // Traverse until the second-to-last node
            while (temp.next != tail) {
                temp = temp.next;
            }
            tail = temp; // Update the tail to the second-to-last node
            tail.next = null; // Remove the last node
        }
        size--; // Decrement the size
    }

    public Node getHead(){
        return head;
    }


    public boolean contains(T value){
        Node temp = head;
        while(temp.next != null){
            if(temp.value == value){
                return true;
            }
            temp = temp.next;

        }
        return false;
    }

    public void delete_Kth(int index){
        int temp =1;
        Node temp_node = head;
        while(temp < index-1){
            temp_node = temp_node.next;
            temp++;
        }
        temp_node.next = temp_node.next.next;
        size --;
    }

    public void reverse (){
        Node prev = null;
        Node curr = head;
        Node nxt;
        tail = head;
        while(curr != null){
           nxt =curr.next;
           curr.next = prev;
           prev =curr;
           curr = nxt;
        }
         head = prev;
    }

    public static void main(String[] args) {
        BuildLinkedList<Integer> bll = new BuildLinkedList<>();
        bll.addLast(1);
        bll.addLast(2);
        bll.addLast(3);
        bll.addLast(4);
        bll.addLast(5);
        bll.delete_Kth(2);
        //bll.reverse();
        System.out.println( bll.contains(3));
    }
}
