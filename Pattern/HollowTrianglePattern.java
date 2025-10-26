public class HollowTrianglePattern {
    public void hollow_triangle_pattern(int n){
        for(int i=0;i<=n;i++){

            for(int j=n;j>=i;j--){
                if(j==i || j==n || i==0){
                    System.out.print("*");
                }else {
                    System.out.print(" ");
                }

            }
            System.out.println();
        }
    }
    public void hollow_triangle_pattern_loop(int i,int k,int j,int end){
        if(k>end){
            System.out.println();
            return;
        }
        if(i==0 || k==0 || k==end){
            System.out.print("*");
        }else{
            System.out.print(" ");
        }
        hollow_triangle_pattern_loop(i,k+1,j,end);
    }
    public void hollow_triangle_pattern_recursion(int i,int n,int end){
        if(i>n){
            return;
        }
        hollow_triangle_pattern_loop(i,0,n,end);

        hollow_triangle_pattern_recursion(i+1,n,end-1);
    }
    public static void main(String[] args) {
        HollowTrianglePattern htp = new HollowTrianglePattern();
//        htp.hollow_triangle_pattern(5);
        htp.hollow_triangle_pattern_recursion(0,5,5);
    }
}
