import java.util.HashMap;
import java.util.Arrays;
public class TwoSum {
    //Time Complexity: O(n²)
    //Space Complexity: O(1)
    public void brute_force(int[] arr, int target){
     int size = arr.length;
     for(int i=0;i<size;i++){
        for(int j=i+1;j<size;j++){
            if(arr[i]+arr[j]==target){
             System.out.println(i+" "+j);
            }
        }
     }
    }
    //Time Complexity: O(N)
    //Space Complexity: O(N)
    public void better(int[] arr,int target){
    int size = arr.length;
    HashMap<Integer,Integer> map = new HashMap<>();
    for(int i=0;i<size;i++){
       if(map.containsKey(target-arr[i])){
           System.out.println(i+" "+map.get(target-arr[i]));
           return;
       }
       map.put(arr[i], i);
    }
    }
    //Time Complexity: O(N)
    //Space Complexity: O(N)
    public void optimal(int[] arr,int target){
    int size = arr.length;
    Arrays.sort(arr);
    int i=0,j=size-1;
    while (i<j) {
        if(arr[i]+arr[j]<target){
            i++;
        }else if(arr[i]+arr[j]>target){
            j--;
        }else{
            System.out.println(arr[i]+" "+arr[j]);
            return;
        }
    }
    }
    public static void main(String[] args) {
        int[] arr = {2,6,5,8,11};
        TwoSum sum = new TwoSum();
        sum.brute_force(arr,14);
        sum.better(arr,14);
        sum.optimal(arr,14);
    }
}
