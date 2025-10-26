public class NumberPyramidPattern {
    public void numberpyramid(int n){
        for(int i=0;i<n;++i){
            for(int k=i;k<n-1;k++){
                System.out.print(" ");
            }
            for(int j=0;j<=i;j++){
             System.out.print(j+1);
            }
            for(int k=i-1;k>=0;k--){
                System.out.print(k+1);
            }
            System.out.println();

        }
    }
    public void printright(int i){
        if(i<=0){
            System.out.println();
            return;
        }
        System.out.print(i);
        printright(i-1);
    }
    public void printleft(int j,int i){
        if(j>i){
            return;
        }
        System.out.print(j+1);
        printleft(j+1,i);
    }
    public void printspace(int i){
        if(i<=0){
            return;
        }
        System.out.print("_");
        printspace(i-1);
    }

    public void numberpyramid_recursion(int n,int i){
        if(n<=0){
            return;
        }
       printspace(n-1);
       printleft(0,i);
       printright(i);
       numberpyramid_recursion(n-1,i+1);
    }
    public static void main(String[] args) {
        NumberPyramidPattern npp =new NumberPyramidPattern();
//        npp.numberpyramid(6);
        npp.numberpyramid_recursion(6,0);
    }
}