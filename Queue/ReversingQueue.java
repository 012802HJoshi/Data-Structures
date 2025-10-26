import java.util.Queue;
import java.util.LinkedList;
import java.util.Stack;

public class ReversingQueue{

    public void reverse(Queue<Integer> queue){
    int size = queue.size();
    Stack<Integer> stack = new Stack<>();
    for(int i =0; i<size; i++){
        stack.push(queue.remove());
    }
    for(int i =0; i<size;i++){
        queue.add(stack.pop());
    }
    System.out.println(queue);
    }

    public static void main(String []args){
    ReversingQueue revqueue = new ReversingQueue();
    Queue<Integer> queue = new LinkedList<>();
    queue.add(10);
    queue.add(20);
    queue.add(30);
    queue.add(40);
    revqueue.reverse(queue);
    }
}