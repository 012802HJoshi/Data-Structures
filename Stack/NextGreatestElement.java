import java.util.Arrays;
import java.util.Stack;

public class NextGreatestElement{
    int[] arr;
    public NextGreatestElement(int [] arr){
       this.arr = arr;
    }

    public int[] getNextGreatest(){
    Stack<Integer> stack = new Stack<>();
    for(int i= arr.length-1;i>=0;i--){
        if(stack.isEmpty()){ 
            stack.push(arr[i]);
            arr[i]= -1;
        }
        else if(stack.peek()>=arr[i]){
            int temp = stack.peek();
            stack.push(arr[i]);
           arr[i] = temp;
        }
        else {
             while(!stack.isEmpty() && stack.peek() <= arr[i]){
                stack.pop();
             }
             if(stack.isEmpty()) 
             {
                stack.push(arr[i]);
                arr[i] = -1;
             }
             else
             {
                 int temp = stack.peek();
                 stack.push(arr[i]);
                 arr[i] = temp;
             }
             
        }
    }
     return arr;
    }

    @Override
    public String toString(){
        return Arrays.toString(arr);
    }


    public static void main(String[] args) {
    int [] arr = {4,12,5,3,1,2,5,3,1,2,4,6};
    NextGreatestElement nxtgrt =new NextGreatestElement(arr);
    nxtgrt.getNextGreatest();
    System.out.println(nxtgrt);
    }
}