public class SquarePattern {
    public void square (int n){
        for(int i=0; i<n;i++){
            for(int j=0;j<n;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    private static void square_recursion_j(int m){
        if(m<0)
        {
            System.out.println();
            return;
        }
        System.out.print("*");
        square_recursion_j(m-1);
    }
    public static void square_recursion(int n,int m) {
        if(n<0){
            return;
        }
        square_recursion_j(m);
        square_recursion(n-1,m);
    }
    public static void main(String [] args) {
        SquarePattern sp = new SquarePattern();
        sp.square(2);
        square_recursion(4,4);

    }
 
}