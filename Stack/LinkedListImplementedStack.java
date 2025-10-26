

public class LinkedListImplementedStack {

    public class Node {
        int value;
        Node next;
        public Node(int value){
         this.value = value;
        }
       }
    Node top_pointer;
    
    int size =-1;

    public void push(int x){
     Node node = new Node(x);
     if(top_pointer == null){
        top_pointer = node;
        top_pointer.next = null;
     }else{
        node.next = top_pointer;
        top_pointer = node;
     }
     size++;
    }

    public int pop(){
        if(top_pointer == null){
            throw new IllegalStateException("Stack underflow: The stack is empty.");
        }
        int popped = top_pointer.value;
        top_pointer = top_pointer.next;
        size--;
        return popped;
    }

    public int peek(){
        if(top_pointer != null){
            return top_pointer.value;
        }
        throw new IllegalStateException("Stack is empty.");
     }

    public static void main(String []args){
     LinkedListImplementedStack stack = new LinkedListImplementedStack();
     stack.push(1);
     stack.push(2);
     stack.push(3);
     stack.push(4);
     System.out.println(stack.pop());
     System.out.println(stack.pop());
     System.out.println(stack.peek());
    }
}
