public class MaxConsecutiveOne{
    public int brute_force(int[] arr){
        int max =0;
        int count =0;
        for(int i=0;i<arr.length;i++){
          if(arr[i]==1 && arr[i+1]==1){
            count++;
          } 
          if( arr[i]==1 && arr[i+1] ==0){
            count++;
            max = count>max ? count :max;
            count = 0;
          }
        }
        return max;
    }
    public static void main(String[] args) {
        int[] arr = {1,1,0,0,0,1,1,1,1,0,0,1,1,1,0,0,0,0,0,0};
        MaxConsecutiveOne consec = new MaxConsecutiveOne();
        System.out.println(consec.brute_force(arr));
        
    }
}