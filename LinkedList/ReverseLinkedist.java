import java.util.Arrays;

public class ReverseLinkedist{
      private Node head;
      private Node tail;
      private int size = 0;
  
      private class Node {
          private int value;
          private Node next;
  
          public Node(int value) {
              this.value = value;
          }
      }
  
      public void addLast(int value) {
          Node n1 = new Node(value);
          if (tail == null) {
              head = tail = n1; // If the list is empty, both head and tail point to the new node.
          } else {
              tail.next = n1; // Link the current tail to the new node.
              tail = n1; // Update the tail to the new node.
          }
          size++;
      }
  
      public void addFirst(int value) {
          Node n1 = new Node(value);
          if (head == null) {
              head = tail = n1; // If the list is empty, both head and tail point to the new node.
          } else {
              n1.next = head; // New node points to the current head.
              head = n1; // Update the head to the new node.
          }
          size++;
      }

      public void reverse(){
       Node prv = null;
       Node cur = head;
       Node nxt;
        tail = head;
       while(cur != null){
        nxt = cur.next;
        cur.next = prv;
        prv = cur;
        cur = nxt;
       }
       head = prv;
      }
     public void toArray() {
       int [] array = new int[size];

        Node current = head;
        int index = 0;
        while (current != null) {
            array[index++] = current.value;
            current = current.next;
        }
        for(int i=0;i<size;i++){
         System.out.println(array[i]);
        }
    }
   public static void main (String []args){
      ReverseLinkedist rv = new ReverseLinkedist();
      rv.addFirst(10);
      rv.addFirst(20);
      rv.addFirst(30);
      rv.addFirst(40);
  
      rv.reverse();
      rv.toArray();
   } 
}
