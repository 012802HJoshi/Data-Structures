public class DiamondPattern {
    public void diamondpattern(int n){
      int space=n/2;
      int star=1;
      for(int i=0;i<=n;i++){
          for(int j=0;j<space;j++){
              System.out.print(" ");
          }
          for(int j=0;j<star;j++){
              System.out.print("*");
          }
          if(i<n/2){
              space--;
              star=star+2;
          }else{
              space++;
              star=star-2;
          }
          System.out.println();
      }
    }
    public void diamondpattern_star(int i, int j){
        if(i>=j){
            System.out.println();
            return;
        }
        System.out.print("*");
        diamondpattern_star(i+1,j);
    }
    public void diamondpattern_space(int i, int j){
        if(i>=j){
            return;
        }
        System.out.print(" ");
        diamondpattern_space(i+1,j);
    }
    public void diamondpattern_recursion(int n,int i,int space,int star){
        if(i>n){
            return;
        }
        diamondpattern_space(0,space);
        diamondpattern_star(0,star);
        if(i<n/2){
            diamondpattern_recursion(n,i+1,space-1,star+2);
        }else{
            diamondpattern_recursion(n,i+1,space+1,star-2);
        }

    }
    public static void main(String[] args) {
        DiamondPattern dp =new DiamondPattern();
        int n=10;
//        dp.diamondpattern(10);
        dp.diamondpattern_recursion(n,0,n/2,1);
    }
}