import java.util.HashSet;
import java.util.Arrays;
import java.util.ArrayList;

public class UnionOfSortedArrays{
    public int[] brute_force(int[] arr1, int[] arr2) {
        HashSet<Integer> set = new HashSet<>();
        //O(N1LOGN1)
        for (int num : arr1) {
            set.add(num);
        }
         //O(N2LOGN2)
        for (int num : arr2) {
            set.add(num);
        }
        //TC -> O(N1LOGN1)+O(N2LOGN2)+O(N1+N2)
        //SC -> O(N1+N2) + O(N1+N2)
        int[] result = new int[set.size()];
        int index = 0;
        for (int val : set) {
            result[index++] = val;
        }
        return result;
    }

    public ArrayList<Integer> optimal(int[] arr1, int[] arr2){
    int i=0,j=0;
    ArrayList<Integer> union = new ArrayList<>();
    while(i<arr1.length && j<arr2.length){
        if(arr1[i]<=arr2[j]){
          if(union.isEmpty() || union.get(union.size()-1) != arr1[i])
          union.add(arr1[i]);
        i++;
        }else{
          if(union.isEmpty() || union.get(union.size()-1) != arr2[j])
          union.add(arr2[j]); 
        j++;
        }
    }
    while(i<arr1.length){
        if(union.get(union.size()-1) != arr1[i]){
            union.add(arr1[i]);
        }
        i++;
    }
    while(j<arr2.length){
        if(union.get(union.size()-1) != arr2[j]){
            union.add(arr2[j]);
        }
        j++;
    }
    return union;
    }

    public static void main(String[] args) {
        int[] arr1 = {1,2,3,4,5,6,7};
        int[] arr2 = {2,3,4,4,4,5,8};        
        UnionOfSortedArrays union = new UnionOfSortedArrays();
        System.out.println(Arrays.toString(union.brute_force(arr1,arr2)));
        System.out.println(union.optimal(arr1,arr2));
    }
}