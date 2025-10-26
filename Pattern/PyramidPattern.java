public class PyramidPattern {
    public void pyramidpattern(int n){
        for(int i=0;i<n;i++){
            for(int k=i;k<n-1;k++){
                System.out.print(" ");
            }
            for(int j=1;j<=2*i-1;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public void printspace(int k){
        if(k<=0){
            return;
        }
        System.out.print("_");
        printspace(k-1);
    }
    public void printstar(int i,int j){
        if(i>j){
            System.out.println();
            return;
        }
        System.out.print("*");
        printstar(i+1,j);
    }
    public void pyramidpattern_recursion(int n,int i){
        if(n<=0){
            return;
        }
        printspace(n-1);
        printstar(1,2*i-1);
        pyramidpattern_recursion(n-1,i+1);
    }
    public static void main(String[] args) {
        PyramidPattern pp =new PyramidPattern();
//        pp.pyramidpattern(6);
        pp.pyramidpattern_recursion(4,1);
    }
}
