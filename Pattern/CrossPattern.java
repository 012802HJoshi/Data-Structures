public class CrossPattern {
    public void crosspattern(int n){
        int start =0;
        int end= n-1;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(start==j || end==j){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            if(i<n/2){
                start++;
                end--;
            }else{
                start--;
                end++;
            }
            System.out.println();
        }
    }
    private void recursion_j(int i, int k,int j,int n){
        if(j>n){
            System.out.println();
            return;
        }
        if(j==i || j==k){
            System.out.print("*");
        }else{
            System.out.print(" ");
        }
        recursion_j(i,k,j+1,n);
    }
    public void recurion_crosspattern(int i,int k,int n){
        if(i>=n){
            return;
        }
        recursion_j(i,k-1,0,n-1);
        recurion_crosspattern(i+1,k-1,n);
    }
    public static void main(String[] args) {
        CrossPattern cp =new CrossPattern();
//        cp.crosspattern(5);
         cp.recurion_crosspattern(0,5,5);
    }
}
