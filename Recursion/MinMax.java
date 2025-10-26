public class MinMax {
    public int minFind(int [] array,int n){
        if(n == array.length){
           return array[0];
        }
        if(array[0]>array[n]){
            int temp =array[n];
            array[n]= array[0];
            array[0]= temp;
        }
        return minFind(array, n+1);
    }
    public int maxFind(int [] arr, int n){
        if(n==arr.length){
            return arr[0];
        }
        if(arr[n]>arr[0]){
            int temp = arr[n];
            arr[n]=arr[0];
            arr[0]=temp;
        }
        return maxFind(arr, n+1);
       
    }
    public static void main(String[] args) {
        MinMax mm =new MinMax();
        int [] arr = {1, 4, 45, 6, -50, 10, 2};
        System.out.println(mm.minFind(arr,0));
        System.out.println(mm.maxFind(arr,0));
    }
}
