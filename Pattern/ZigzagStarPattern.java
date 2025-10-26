public class ZigzagStarPattern {
    public void zigzagstarpattern(int n){
       for(int i=1;i<=n;i++){
           if(i%2==0){
               System.out.print(" ");
           }
           for(int j=0;j<n;j++){
               System.out.print("*");
           }
           System.out.println();
       }
    }
    public void zigzag_print(int i, int n){
        if(i>=n){
            System.out.println();
            return;
        }
        System.out.print("*");
        zigzag_print(i+1,n);
    }
    public void zigzagstarpattern_recursion(int n,int i){
        if(i>n){
            return;
        }
        if(i%2==0){
            System.out.print(" ");
            zigzag_print(0,n);
        }else {
            zigzag_print(0, n);
        }
        zigzagstarpattern_recursion(n,i+1);
    }
    public static void main(String[] args) {
        ZigzagStarPattern zsp=new ZigzagStarPattern();
//        zsp.zigzagstarpattern(6);
        zsp.zigzagstarpattern_recursion(6,1);
    }
}
