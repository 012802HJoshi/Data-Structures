import java.util.Arrays;

public class TrappingRainWater{
   public int[] prefix(int[] arr){
     int n = arr.length;
     int[] prefix = new int[n];
     prefix[0] = arr[0];
     for(int i =1; i<n;i++){
      prefix[i] = prefix[i-1]>arr[i] ? prefix[i-1] : arr[i];
     }
     return prefix;
   }

   public int[] suffix(int[] arr){
    int n= arr.length;
    int[] suffix = new int[n];
    suffix[n-1] = arr[n-1];
    for(int i=n-2;i>=0;i--){
        suffix[i] = suffix[i+1]>arr[i] ? suffix[i+1]:arr[i] ;
    }
    return suffix;
   }
    public int trappingRainWater(int[] arr){
    int[] prefixArray = prefix(arr);
    int[] suffixArray = suffix(arr);
    int waterTrapped =0;
    for(int i=0;i<arr.length;i++){
        waterTrapped += Math.min(prefixArray[i],suffixArray[i]) - arr[i];
    }
    return waterTrapped;
    }

    public static void main(String args[]){
    int[] arr ={0,1,0,2,1,0,1,3,2,1,2,1};
    TrappingRainWater rain = new TrappingRainWater();
    System.out.println(rain.trappingRainWater(arr));
    }
}