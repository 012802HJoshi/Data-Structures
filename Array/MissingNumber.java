public class MissingNumber {
    //BRUTE FORCE PICK EACH NUMBER AND THE CHECK IF PRESENT
    //Time Complexity: O(n²)
    // Space Complexity: O(1)
    public int brute_force(int[] arr){
        for(int i=1;i<arr.length+1;i++){
            int flag =0;
            for(int j=0;j<arr.length;j++){
              if(i == arr[j]){
                flag =1;
              }
            }
            if(flag == 0){
                return i;
            }
        }
      return -1;
    }
    //BETTER 2 METHODS CHECK NUMBERS With HASHING INTO THE ARRAY
    //Time Complexity: O(2N)
    // Space Complexity: O(N)
    public int better(int[] nums){
        int size = nums.length;
        int[] hashed = new int[size+1];
        for(int i=0;i<size;i++){
                hashed[nums[i]] = 1;
        }

        for(int i=0;i<size+1;i++){
            if(hashed[i]==0){
                return i;
            }
        }
        return size+1;
    }
    public int optimal_sum(int[] nums){
        int size = nums.length;
        int n = size*(size+1)/2;
        int sum =0;
        for(int i=0;i<size;i++){
           sum += nums[i];
        }
        return n-sum;
    }
    
    public int optimal_xor(int[] nums){
        int size = nums.length;
        int xor =0;
        int xor2 =0;
        for(int i=0;i<size;i++){
           xor^=nums[i];
           xor2^=i+1;
        }
        return xor^xor2;
    }
    
    public static void main(String[] args){
        int[] arr = {0,1,2,3,4,5,6,7,8,10};
        MissingNumber missing = new MissingNumber();
        System.out.println(missing.brute_force(arr));        
        System.out.println(missing.better(arr));
        System.out.println(missing.optimal_sum(arr));
        System.out.println(missing.optimal_xor(arr));
    }
}
