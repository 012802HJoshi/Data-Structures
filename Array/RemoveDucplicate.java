import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class RemoveDucplicate {
    //TC -> 0(NlogN+N)
    //SC -> 0(N)
    public int[] brute(int[] arr){
        Set<Integer> set = new HashSet<>();
        for(int i=0;i<arr.length;i++){
           set.add(arr[i]);
        }
        Arrays.fill(arr, 0);
        int i=0;
        for(int val:set){
            arr[i]=val;
            i++;
        }
      return arr;
    }
    //2 pointer Approach
    //TC -> O(N)
    //SC -> O(1)
    public int[] optimal(int[] arr){
        int size = arr.length;
        int pointer = 0;
    for(int i =1;i<size;i++){
        if(arr[i]!=arr[0]){
            arr[++pointer] = arr[i];
        }
    }
    return arr;
    }
    public static void main(String[] args){
        int[] arr = {1,1,2,2,2,3,4,5,5,5,5,6};
        RemoveDucplicate removeduplicate = new RemoveDucplicate();
        System.out.println(Arrays.toString(removeduplicate.brute(arr)));
         System.out.println(Arrays.toString(removeduplicate.optimal(arr)));
    }
    
}
