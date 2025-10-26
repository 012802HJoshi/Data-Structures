public class SingleNumber136{
    public int singleNumber(int[] nums){
        int n= nums.length;
        int result = 0;
        for(int i=0;i<n;i++){
           result ^=nums[i];
        }
        return result;
    }
    public static void main(String[] args) {
        int[] arr ={4,1,2,1,2};
        SingleNumber136 single = new SingleNumber136();
       System.out.println(single.singleNumber(arr)); 
    }
}