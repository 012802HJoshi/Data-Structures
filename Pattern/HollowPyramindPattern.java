public class HollowPyramindPattern {
    public void hollow_pyramid_pattern(int n){
        for(int i=0;i<n;i++ ){
            for(int k=i;k<n;k++){
                System.out.print(" ");
            }
            for(int j=0;j<=i*2;j++){
                if(j==0 || j==i*2 || i==n-1){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }

            }
            System.out.println();
        }
    }
    public void hollow_pyramid_pattern_space(int i ,int n){
        if(i>n){
            return;
        }
        System.out.print(" ");
        hollow_pyramid_pattern_space(i+1 ,n);
    }
    public void hollow_pyramid_pattern_star(int start, int i,int n){
        if(start>i){
            System.out.println();
            return;
        }
        if(start==0 || start==i || i/2==n){
            System.out.print("*");
        }else{
            System.out.print(" ");
        }

        hollow_pyramid_pattern_star(start+1,i,n);
    }
    public void hollow_pyramid_pattern_recursion(int i,int n){
        if(i>n){
            return;
        }
        hollow_pyramid_pattern_space(i,n);
        hollow_pyramid_pattern_star(0,i*2,n);
     hollow_pyramid_pattern_recursion(i+1,n);
    }
    public static void main(String[] args) {
        HollowPyramindPattern hpp =new HollowPyramindPattern();
//        hpp.hollow_pyramid_pattern(10);
        hpp.hollow_pyramid_pattern_recursion(0,10);
    }
}
