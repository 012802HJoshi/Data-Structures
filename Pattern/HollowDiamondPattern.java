public class HollowDiamondPattern {
    public void hollow_diamond_pattern(int n){
      int one=n/2;
      int two=n/2;
      for(int i=0;i<=n;i++){
          for(int j=0;j<=n;j++){
              if(j==one || j==two){
                  System.out.print("*");
              }else{
                  System.out.print(" ");
              }
          }
          if(i<n/2){
              one--;
              two++;
          }else{
              one++;
              two--;
          }
          System.out.println();
      }
    }
    public static void main(String[] args) {
        HollowDiamondPattern hdp = new HollowDiamondPattern();
        hdp.hollow_diamond_pattern(10);
    }
}