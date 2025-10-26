public class QueueImplementationLinkedList{
    public class Node {
        int value;
        Node next;
    public Node(int value){
        this.value = value;
    }

    }
    Node front_pointer;
    Node rear_pointer;

    public void enqueue(int value){
     Node node = new Node(value);
     if(front_pointer == null){
        front_pointer = rear_pointer = node;
     }else{
        rear_pointer.next = node;
        rear_pointer = node;
     }
    }
    
    public int dequeue(){
        if(front_pointer == null){
             throw new IllegalStateException();
        }
        Node temp = front_pointer;
        front_pointer = front_pointer.next; 
        temp.next = null;
        return temp.value;
    }

    public static void main(String[] args) {
        QueueImplementationLinkedList queue = new QueueImplementationLinkedList();
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
    }
}