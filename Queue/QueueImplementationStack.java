import java.util.Stack;
public class QueueImplementationStack{
      Stack<Integer> stack_one = new Stack<>();
      Stack<Integer> stack_two = new Stack<>();

    public void enqueue(int item){
        stack_one.push(item);
       
    }
    public int dequeue(){
        if(stack_two.isEmpty()){
            while(!stack_one.isEmpty()){
                stack_two.push(stack_one.pop());
            }
        }
       return stack_two.pop();

    }

    public static void main(String []args){
    QueueImplementationStack queue = new QueueImplementationStack();
    queue.enqueue(1);
    queue.enqueue(2);
    queue.enqueue(3);
    System.out.println(queue.dequeue());
    queue.enqueue(4);
    System.out.println(queue.dequeue());
    System.out.println(queue.dequeue());
    System.out.println(queue.dequeue());
    }
}