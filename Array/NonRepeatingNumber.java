public class NonRepeatingNumber {
    public int optimal(int[] arr){
        int sum =0;
        for(int i=0;i<arr.length;i++){
          sum ^= arr[i];
        }
        return sum;
    }
    public static void main(String[] args) {
        int[] arr = {1,2,3,2,3,1,7};
        NonRepeatingNumber nonrep = new NonRepeatingNumber();
        System.out.println(nonrep.optimal(arr));
      
    }
}
