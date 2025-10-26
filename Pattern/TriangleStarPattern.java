public class TriangleStarPattern {
    public void triangle_star_pattern(int n){
        for(int i=0;i<n;i++){
            for(int k=i;k<n;k++){
                System.out.print(" ");
            }
            for(int j=0;j<=i;j++){

                System.out.print("*");
                System.out.print(" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        TriangleStarPattern tsp =new TriangleStarPattern();

        tsp.triangle_star_pattern(10);
    }
}
