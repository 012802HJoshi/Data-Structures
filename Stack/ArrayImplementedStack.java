import java.util.Stack;
public class ArrayImplementedStack {
    int top_pointer;
    int capacity;
    private int[] stackArray;

    public  ArrayImplementedStack (int capacity){
      top_pointer = -1;
      stackArray = new int[capacity];
    }

    public int push(int item){
       stackArray[++top_pointer] = item;
       if(top_pointer == capacity-1){
         throw new StackOverflowError();
       }
       return stackArray[top_pointer];
    }

    public int pop(){
        if(top_pointer == -1){
            throw new IllegalStateException();
        }
        return stackArray[top_pointer--];
    }

    public int peek(){
        if(top_pointer == -1){
            System.out.println("Stack is Empty");
            return -1;
        }
        return stackArray[top_pointer];
    }

    public int size(){
        return top_pointer+1;
    }
    
    public boolean isEmpty(){
        return (top_pointer==-1);
    }

    public static void main(String []args){
        ArrayImplementedStack stackArray =new ArrayImplementedStack(5);
        System.out.println("pushed ->"+" "+stackArray.push(2));
        stackArray.push(3);
        stackArray.push(4);
        stackArray.push(5);
        stackArray.push(6); 
        System.out.println("poped -> "+" "+ stackArray.pop());
        System.out.println("peek -> "+" "+ stackArray.peek());
        System.out.println("size -> "+" "+ stackArray.size());

        // BUILD THIS STACK USING ARRAY
        // Stack<Integer> stack = new Stack<>();
        // stack.push(4);
        // stack.push(5);
        // stack.push(6);
        // stack.push(7);
        // System.out.println(stack);
        // int pop =stack.pop();
        // System.out.println(pop);
        // int peek =stack.peek();
        // System.out.println(peek);
    }
}
