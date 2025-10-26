import java.util.Arrays;
class MoveAllZerosToTheEnd{
    
    public int[] brute_force(int[] arr){
       int size = arr.length;
       int[] temp = new int[size];
       int j=0;
       for(int i=0;i<size;i++){
        if(arr[i] !=0){
            temp[j] = arr[i];
            j++;
        }
       }
       for(int i=0;i<size;i++){
         arr[i]=temp[i];
       }
       return arr;
    }
    //No Extra Space 0(1)
    //
    public int[] optimal(int[] arr){
        int size = arr.length;
        int j=-1;
        for(int i=0;i<size;i++){
          if(arr[i]==0){
            j=i;
            break;
          }
        }

        for(int i=j+1;i<size;i++){
         if(arr[i]!=0){
          int temp = arr[i];
          arr[i] = arr[j];
          arr[j] = temp;
          j++;
         }
        }
        return arr;
    }

    public static void main(String[] args){
        int[] arr = {1,2,0,4,5,0,6,6,0,0,2,1};
        MoveAllZerosToTheEnd move = new MoveAllZerosToTheEnd();
        System.out.print(Arrays.toString(move.brute_force(arr))); 
        System.out.print(Arrays.toString(move.optimal(arr))); 
    }
}