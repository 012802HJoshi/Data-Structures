import java.util.HashMap;
public class LongestSubArraywithsumk {
    //SubArray Means Contagious part of the array 
    //Time Complexity: O(n²)
    // Space Complexity: O(1)
    public int brutef_force(int[] arr, int target){
        int size = arr.length;
        int length =0;
        
        for(int i=0;i<size;i++){
            int minlength =0;
            int sum=0;
            for(int j=i;j<size;j++){
              if(sum<target){
                sum+=arr[j];
                minlength++;
              }else if(sum == target){
                length =length < minlength ? minlength:length;
              }else{
                break;
              }
            }
        }
     return length;
    }
    //Better Solution is Provided by Hashing and Prefix Sum
    public int better(int[] arr, int target){
      int n= arr.length;
      HashMap<Integer,Integer> map = new HashMap<>(); 
      int sum =0;
      int maxcount=0;
      for(int i=0;i<n;i++){
        sum+=arr[i];

        if(sum==target){
          maxcount=Math.max(maxcount,i+1);
        }
        if(map.containsKey(sum-target)){
          maxcount=Math.max(maxcount,i-map.get(sum-target));
        }
        if(!map.containsKey(sum)){
          map.put(sum,i);
        }
      }
      return maxcount;
    }
    // Using 2 pointer Approach 
    public int optimal(int[] arr, int target){
      int n= arr.length;
      int maxCount=0;
      int sum=0;
      int i=0,j=0;
      while(j<n){
        sum +=arr[j];
        while (sum > target && i <= j) {
          sum -= arr[i];
          i++;
        }
        if(sum==target){
          maxCount =Math.max(maxCount, j-i+1);
        }
        j++;
      }
      return maxCount;
    }
    public static void main(String[] args) {
        int[] arr = {1,2,3,1,1,1,1,2,3};
        LongestSubArraywithsumk subarray = new LongestSubArraywithsumk();
        System.out.println(subarray.brutef_force(arr,4));
        System.out.println(subarray.better(arr,5));
        System.out.println(subarray.optimal(arr,5));
    }
}
