public class NumberPattern {
    public void numberpattern(int n){
        for(int i=0;i<n;i++){
            for(int j=0;j<=i;j++){
                System.out.print(j+1);
            }
            System.out.println();
        }
    }
    public void printnumber(int i,int j){
        if(i<=j){
            System.out.print(j+1);
            System.out.println();
            return;
        }
        System.out.print(j+1);
        printnumber(i,j+1);
    }
    public void numberpattern_recursion(int n,int i){
        if(i>=n){
            return;
        }
        printnumber(i,0);
        numberpattern_recursion(n,i+1);
    }
    public static void main(String[] args) {
        NumberPattern np =new NumberPattern();
//        np.numberpattern(6);
        np.numberpattern_recursion(6,0);
    }
}