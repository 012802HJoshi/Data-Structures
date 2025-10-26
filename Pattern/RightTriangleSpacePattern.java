public class RightTriangleSpacePattern {
    public void rightTriangleSpace(int n){
        for(int i=0;i<n;i++){
            for(int k=i;k<n-1;k++){
                System.out.print(" ");
            }
            for(int j=0;j<=i;j++){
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
        if(n>=j){
            System.out.print('*');
            System.out.println();
            return;
        }
        System.out.print("*");
        printstar(j-1,n);
    }
    public void rightTriangleSpace_Recursion(int n,int i){
        if(n<=0){
            return;
        }
        printspace(n-1);
        printstar(0,i);
        rightTriangleSpace_Recursion(n-1,i-1);
    }

    public static void main(String[] args){
     RightTriangleSpacePattern rtsp =new RightTriangleSpacePattern();
     rtsp.rightTriangleSpace(5);
//        rtsp.rightTriangleSpace_Recursion(3,0);
    }
}
