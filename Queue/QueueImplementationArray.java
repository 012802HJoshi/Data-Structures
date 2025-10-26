import java.util.Arrays;

class QueueImplementationArray{
    private int[] queueArray;
    int front_pointer;
    int rear_pointer;
    int count;

    public QueueImplementationArray(int capacity){
     queueArray =  new int[capacity];
    }

    public void enqueue(int item){
        if(count >= queueArray.length){
            throw new StackOverflowError();
        }
        rear_pointer = rear_pointer%queueArray.length;
        queueArray[rear_pointer++]= item;
        count++;
    }

    public void dequeue(){
    //    if(count >= queueArray.length){
    //         throw new StackOverflowError();
    //     }
        front_pointer= front_pointer%queueArray.length;
        queueArray[front_pointer++]= 0;
        count--;
    }
 
    public String toString(){
        return Arrays.toString(queueArray);
    }

    public static void main(String []args){
      QueueImplementationArray queue = new QueueImplementationArray(5);
      queue.enqueue(1);
      queue.enqueue(2);
        queue.dequeue();
      queue.enqueue(3);
      queue.enqueue(4);
      queue.enqueue(5);
      queue.dequeue();
      queue.enqueue(6);
    //     queue.dequeue();
    //   queue.enqueue(7);
      System.out.println(queue);
    }
}