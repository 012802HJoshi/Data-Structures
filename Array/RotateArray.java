import java.util.Arrays;
public class RotateArray{
    //Time Complexity -> O(N^2)
    //Space Complexity of the Algorithm -> O(N) because a array is being used
    //Extra Space of the Algorithm -> O(1) array is already present and we are using nothing more
    public String rotate(int[] nums, int k){
        int n = nums.length-1;
        for(int shift=0;shift<k;shift++){
            int last=nums[n];
            for(int i=n;i>=1;i--){
                nums[i]=nums[i-1];
                System.out.print(i);
            }
            nums[0]=last;
        }
        return Arrays.toString(nums);
    }
    //Time Complexity -> O(N)
    //Extra  Space Complexity -> O(N) Because we are taking an Extra array
    public String rotateON(int[] nums, int k){
        int n = nums.length;
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i]=nums[i%n-k];
        }
        return Arrays.toString(arr);
    }
    //Time Complexity -> O(N)
    //Extra  Space Complexity -> O(1) No Extra Array used
    public String optimal(int[] nums, int k){
        int n = nums.length;
    reverse(nums,0,k-1);
    reverse(nums,k,n-1);
    reverse(nums,0,n-1);
    return Arrays.toString(nums);
    }
    
    public int[] reverse(int[] nums, int start, int end){
        while(start<end){
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
        return nums;
    }

      
    public static void main(String[] args) {
        RotateArray rotate = new RotateArray();
        int[] arr = {1, 2, 3, 4, 5, 6, 7};
    //    System.out.print(rotate.rotateON(arr,2));
       System.out.print(rotate.optimal(arr,2));
    }
}