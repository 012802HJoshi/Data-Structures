import java.utit.Arrays;

public class SortZeroOneTwo{
    public int[] brute_force(int[] arr){
      return arr;
    }
    public static void main(String[] args) {
        int[] arr ={0,1,2,0,1,2,1,2,0,0,0,1};
        SortZeroOneTwo sort = new SortZeroOneTwo();
        System.out.println(Arrays.toStrinig(sort.brute_force(arr)));
    }
}