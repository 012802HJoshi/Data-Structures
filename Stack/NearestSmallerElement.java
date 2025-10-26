import java.util.Stack;
import java.util.Arrays;

public class NearestSmallerElement{
    public int[] nearestSmallest(int[] arr){
      int size = arr.length;
      int[] result = new int[size];
      Stack<Integer> stack = new Stack<>();
         
      for(int i=0;i<size;i++){
       while(!stack.isEmpty() && stack.peek() >= arr[i]){
            stack.pop();
        }
      if(stack.isEmpty()){ stack.push(arr[i]); result[i] =-1;}
      else if(stack.peek() <= arr[i]){
        result[i] = stack.peek();
        stack.push(arr[i]);
      }
      else{
        if(stack.isEmpty()) result[i] = -1;
        stack.push(arr[i]);
      }
      }
      return result;
    }


    public static void main(String[] args){
        int[] arr = {5,7,9,6,7,4,5,1,3,7};
        NearestSmallerElement nse = new NearestSmallerElement();
        int[] result=nse.nearestSmallest(arr);
        System.out.println(Arrays.toString(result));
    }
}