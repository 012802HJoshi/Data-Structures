import java.util.Stack;

public class BuildDoublyLinkedList<T> {
    private Node Head;
    private Node Tail;
    private int size = 0;

    private  class Node{
        private T value;
        private Node next;
        private Node previous;
        public Node(T data){
            this.value = data;
        }
    }

    public void addFirst(T data){
        Node node = new Node(data);
        if(Head == null){
            Head = Tail = node;
        }else{
            node.next = Head;
            Head.previous =node;
            Head = node;
        }
        size++;
    }

    public void addLast(T data){
       Node node = new Node(data);
       if(Head == null){
           Head = Tail = node;
       }else{
           Tail.next = node;
           node.previous = Tail;
           Tail = node;
       }
       size++;
    }

    public void deleteFirst(){
        if(Head == null){
            return;
        }else if(Head == Tail){
            Head = Tail = null;
        }else{
            Head = Head.next;
            Head.previous.next = null;
            Head.previous = null;
        }
        size--;
    }

    public void deleteLast(){
        if(Head == null){
            return;
        }else if(Head == Tail){
            Head = Tail = null;
        }else{
            Tail =Tail.previous;
            Tail.next.previous = null;
            Tail.next = null;
        }
        size--;
    }

    public void delete_Kth(int index){
        int temp = 1;
        Node temp_Node = Head;
        while(temp < index-1){
            temp_Node = temp_Node.next;
            temp++;
        }
        temp_Node.next = temp_Node.next.next;
        temp_Node.next.previous = temp_Node;
        size--;
    }

    public void insert_Kth(int index, T data){
        Node node = new Node(data);
        int temp = 1;
        Node temp_Node = Head;
        while(temp < index-1){
            temp_Node = temp_Node.next;
            temp++;
        }
        Node temp2_Node = temp_Node.next;
        temp_Node.next = node;
        node.previous = temp_Node;
        temp2_Node.previous =node;
        node.next = temp2_Node;
        size++;
    }


    public T  convertDoublyLinkedList(T[] array){
        for(int i = 0;i<array.length;i++){
            addLast(array[i]);
        }
        return Head.value;
    }


public void reverseByStack(){
       Stack<T> stack = new Stack<>();
        Node temp_Node = Head;
        while(temp_Node.next != null){
            temp_Node = temp_Node.next;
            stack.push(temp_Node.value);
        }
       temp_Node = Head;
        while(temp_Node.next != null){
            temp_Node.value = stack.pop();
            temp_Node = temp_Node.next;
        }
}

   public void reverseByInPace(){
        Node current = Head;
        Node temp = null;
        while(current != null){
           temp = current.next;
           current.next = current.previous;
           current.previous = temp;

           current = current.previous;
        }
        Node oldHead = Head;
        Head = Tail;
        Tail = oldHead;
   }


    public static void main(String[] args) {
        BuildDoublyLinkedList<String> bdll = new BuildDoublyLinkedList<>();
        bdll.addFirst("Fourth");
        bdll.addFirst("Third");
        bdll.addFirst("Second");
        bdll.addFirst("First");
        bdll.addLast("Fifth");
        bdll.addLast("Sixth");
//        bdll.deleteFirst();
//        bdll.deleteLast();
//        bdll.find_Kth
        String[] arr ={"A","B","C","D","E"};
        BuildDoublyLinkedList<String> bdll2 = new BuildDoublyLinkedList<>();
        String value =bdll2.convertDoublyLinkedList(arr);
        bdll2.delete_Kth(3);
        bdll2.insert_Kth(3,"C");
        bdll2.reverseByInPace();
//        bdll2.reverseByStack();
        System.out.println( value);

    }
}
