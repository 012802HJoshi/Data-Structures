public class PyramidInvertedPattern {
    public void pyramidInvertedPattern(int n){
        for(int i=n;i>0;i--){
            for(int k=0;k<n-i;k++){
                System.out.print("_");
            }
            for(int j=0;j<i*2-1;j++){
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
        if(i>=j){
            System.out.println();
            return;
        }
        System.out.print("*");
        printstar(i+1,j);
    }
    public void pyramidInvertedPattern_recursion(int n,int k){
        if(n<=0){
            return;
        }
    printspace(k);
    printstar(0,2*n-1);
    pyramidInvertedPattern_recursion(n-1,k+1);
    }
    public static void main(String[] args) {
        PyramidInvertedPattern pip = new PyramidInvertedPattern();
//      pip.pyramidInvertedPattern(6);
        pip.pyramidInvertedPattern_recursion(5,0);
    }
}
