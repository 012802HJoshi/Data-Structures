import java.util.ArrayList;

public class IntersectionOfSortedArray{
    // Time Complexity -> O(N1*N2)
    // Space Complexity -> O(N2)
    public ArrayList<Integer> brute_force(int[] arr1,int[] arr2){
    ArrayList<Integer> intersection = new ArrayList<>();
    int i=0,visited=0;
    
    while(visited<arr1.length && visited<arr2.length && i<arr2.length){
     for(int k=visited;k<arr1.length;k++){
        if(intersection.isEmpty() && arr1[k]==arr2[i]){
        intersection.add(arr1[k]);
        visited = i;
        break;
        }
        if(!intersection.isEmpty() && arr1[k]==arr2[i] && intersection.get(intersection.size()-1)!= arr1[k]){
         intersection.add(arr1[k]);
         visited = i;
         break;
        }
        }
       i++;
     }
    return intersection;
    }


    public ArrayList<Integer> optimal(int[] arr1,int[] arr2){
    ArrayList<Integer> intersection = new ArrayList<>();
    int i=0;
    int j=0;
    int sizesm = arr1.length<arr2.length ? arr1.length : arr2.length;
    while(i<sizesm){
     if(intersection.isEmpty()){ 
        if(arr1[i]<arr2[j]) i++;
        if(arr1[i]== arr2[j]){
        intersection.add(arr1[i]);
        i++;
        j++;
     }
     }
     if(arr1[i]<arr2[j]){
        i++;
     }
     if(arr1[i]== arr2[j] && intersection.get(intersection.size()-1)!=arr1[i]){
        intersection.add(arr1[i]);
        i++;
        j++;
     }
    }
    return intersection;
    }
    public static void main(String[] args) {
    int[] arr1 = {1,2,2,3,3,4,5,6};
    int[] arr2 = {2,3,3,5,6,6,7};
    IntersectionOfSortedArray intersection = new IntersectionOfSortedArray();
    System.out.println(intersection.brute_force(arr1,arr2));
    System.out.println(intersection.optimal(arr1,arr2));
    }
}