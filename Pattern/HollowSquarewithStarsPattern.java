public class HollowSquarewithStarsPattern {
    public void hollowsquare_start(int n){
        for(int i=0;i<n;i++){
            if(i==0 || i==n-1){
                for(int j=0;j<n;j++){
                    System.out.print("*");
                }
                System.out.println();
            }else{
                for(int j=0;j<n;j++){
                    if(j==0 || j==n-1) {
                        System.out.print("*");
                    }else if (i==n/2 && j==n/2) {
                        System.out.print("*");
                    } else{
                        System.out.print(" ");
                    }

                }
                System.out.println();
            }
        }
    }
    public void square_print(int n,int i,int j){
        if(j>=n){
            System.out.println();
            return;
        }
        System.out.print("*");
        square_print(n,i,j+1);
    }
    public void square_horizontal_print(int n,int i,int j){
        if(j>=n){
            System.out.println();
            return;
        }
        if(j==0 || j==n-1){
            System.out.print("*");
        } else if (i==n/2 && j==n/2) {
            System.out.print("*");
        } else{
            System.out.print(" ");
        }
        square_horizontal_print(n,i,j+1);
    }
    public void hollowsquare_recursion(int n,int i,int j){
       if(i>=n){
           return;
       }
       if(i==0 || i==n-1) {
           square_print(n, i, j);
       }else{
           square_horizontal_print(n,i,j);
       }
       hollowsquare_recursion(n,i+1,j);
    }
    public static void main(String[] args) {
        HollowSquarewithStarsPattern hswp = new HollowSquarewithStarsPattern();
//        hswp.hollowsquare_start(5);
          hswp.hollowsquare_recursion(5,0,0);
    }
}
