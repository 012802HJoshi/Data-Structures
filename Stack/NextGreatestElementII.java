import java.util.Arrays;
import java.util.Stack;

public class NextGreatestElementII{

   public int[] getNextGreatest(int[] arr){  //O(n^2) Time Complexity
    int size = arr.length;
    int[] result = new int[size];
    Arrays.fill(result, -1);

    for(int i =0;i<size;i++){
        for(int j =1+i;j<size+i;j++){
            int indx =j%size; 
            if(arr[indx] > arr[i]){
             result[i]=arr[indx];
             break;
            }
        }
    }
     return result;
   }

    public int[] getNextGreatestByStack(int[] arr){  //O(n) Time Complexity
    int size = arr.length;
    int[] result = new int[size];
    Stack<Integer> stack = new Stack<>();

    for(int i=2*size-1;i>=0;i--){
    while(!stack.isEmpty() && stack.peek() <= arr[i%size]) stack.pop();

    if(i<size){
        if(!stack.isEmpty()) result[i] = stack.peek();
        else result[i] = -1;
    }
    stack.push(arr[i%size]);
    }
     return result;
   }

    public static void main(String[] args){
        int[] nums = {2,10,12,1,11};
        NextGreatestElementII nxtgrt2 = new NextGreatestElementII();
        // int[] arr=nxtgrt2.getNextGreatest(nums);
        int[] arr=nxtgrt2.getNextGreatestByStack(nums);
        System.out.println(Arrays.toString(arr));
    }
}