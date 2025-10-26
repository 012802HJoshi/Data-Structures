public class RightTriangleInvertedPattern {
    public void rightInverted(int n){
        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public void rightInverted_print(int n){
        if(n==0){
            System.out.println();
            return;
        }
        System.out.print("*");
        rightInverted_print(n-1);
    }
    public void rightInverted_recursion(int n){
        if(n==0){
            return;
        }
        rightInverted_print(n);
        rightInverted_recursion(n-1);
    }

    public static void main(String[] args){
        RightTriangleInvertedPattern rtip = new RightTriangleInvertedPattern();
//        rtip.rightInverted(5);
        rtip.rightInverted_recursion(5);
    }
}
