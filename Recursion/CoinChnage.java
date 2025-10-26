import java.util.ArrayList;

public class CoinChnage {
    public ArrayList<String> coinChange(int arr [],int sum){
      if(sum == 0){
        ArrayList<String> al = new ArrayList<>();
        al.add("");
        return al;
      }
      if(sum<0){
        ArrayList<String> al = new ArrayList<>();
        return al;
      }
      ArrayList<String> tea = new ArrayList<>();
      for(int i=0; i<arr.length;i++){
        if(sum >= arr[i]){
        ArrayList<String> al = coinChange(arr, sum-arr[i]);
        for(String str : al){
            String s = Integer.toString(arr[i]);
            tea.add(str+s );
        }
        }
      }
      return tea;
    }
    public static void main(String[] args) {
        CoinChnage cc=new CoinChnage();
        int [] arr = {1,2,3};
      System.out.println(cc.coinChange(arr,4));  
    }
}
