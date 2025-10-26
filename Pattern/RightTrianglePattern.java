public class RightTrianglePattern {
    public void righttriangle(int n){
        for(int i=0;i<n; i++ ){
            for(int j=0;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public void righttrinangle_print(int m){
        if(m<0){
            System.out.println();
            return;
        }
        System.out.print('*');
        righttrinangle_print(m-1);
    }
    public void righttriangle_recursion(int n, int i){
        if(n==i){
            return;
        }
        righttrinangle_print(i);
        righttriangle_recursion(n,i+1);
    }
    public static void main(String args[]){
        RightTrianglePattern rtp =new RightTrianglePattern();
        // rtp.righttriangle(5);
        rtp.righttriangle_recursion(5,0);
    }
}
