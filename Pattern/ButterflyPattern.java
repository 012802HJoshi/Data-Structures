
public class ButterflyPattern {
    public void butterflypattern(int n){
      int spaces= 2*n-1;
      int star= 1;
      for(int i=0;i<2*n-1;i++){
          if(i<n){
              spaces=spaces-2;
              star++;
          }else{
              spaces=spaces+2;
              star--;
          }
          for(int j=1;j<star;j++){
              System.out.print("*");
          }
          for(int k=1;k<=spaces;k++){
              System.out.print("_");
          }
          for(int j=1;j<star;j++){
            if(j!=n){
                System.out.print("*");
            }
          }
          System.out.println();
      }
    }
    public static void main(String[] args) {
        ButterflyPattern bp =new ButterflyPattern();
        bp.butterflypattern(5);
    }
}

