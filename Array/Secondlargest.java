import java.util.Arrays;

public class Secondlargest{
      //O(N+N) = O(NlogN)
    public int brute(int[] arr){
        int size = arr.length;
        Arrays.sort(arr);
        for(int i=size-1;i>0;i--){
            if(arr[i]>arr[i-1]){
                return arr[i-1];
            }
        }
        return -1;
    }
    //O(N+N) = O(2N)
    public int better(int[] arr){
        int size = arr.length;
        int largest = Integer.MIN_VALUE;
        int secondlargest =Integer.MIN_VALUE;
        for(int i=0;i<size;i++){
            if(arr[i]>largest){
                 largest = arr[i]; 
            }
        }
        for(int i=0;i<size;i++){
            if(largest > arr[i] && secondlargest < arr[i]){
               secondlargest = arr[i];
            }
        }
        return secondlargest;
    }
    //O(N)
    public int optimal(int[] arr){
        int size = arr.length;
        int largest = arr[0];
        int secondlargest = Integer.MIN_VALUE;
        for(int i=1;i<size;i++){
          if(largest < arr[i]){
            secondlargest =largest;
            largest =arr[i];
          }
        }
        return secondlargest;
    }
    public static void main(String[] args){
        int[] arr ={1,2,4,7,7,5};
        Secondlargest second = new Secondlargest();
        System.out.println(second.brute(arr));
        System.out.println(second.better(arr));
        System.out.println(second.optimal(arr));
    }
}