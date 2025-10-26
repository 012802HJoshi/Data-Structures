public class RightTriangleSpaceInvertedPattern {
    public void rightTriangleSpaceInverted(int n){
        for(int i=0;i<n;i++){
            for(int k=0;k<i;k++){
                System.out.print(" ");
            }
            for(int j=i;j<n;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public void printspace(int k){
        if(k<=0){
            return;
        }
        System.out.print(" ");
        printspace(k-1);
    }
    public void printstar(int j,int n){
        if(n<=j){
            System.out.println();
            return;
        }
        System.out.print("*");
        printstar(j+1,n);
    }
    public void rightTriangleSpaceInverted_Recursion(int n,int k,int j){
        if(n<=0){
            return;
        }
        printspace(k);
        printstar(j,n);
        rightTriangleSpaceInverted_Recursion( n-1,k+1,j);
    }
    public static void main (String[] args){
        RightTriangleSpaceInvertedPattern rtsip =new RightTriangleSpaceInvertedPattern();
//        rtsip.rightTriangleSpaceInverted(5);
        rtsip.rightTriangleSpaceInverted_Recursion(5,0,0);
    }
}
