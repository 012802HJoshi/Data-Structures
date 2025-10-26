public class HourGlassPattern {
    public void hourglasspattern(int n){
        int spaces=0;
        int star=n/2+1;
        for(int i=0;i<=n;i++){
            for(int k=0;k<spaces;k++){
                System.out.print(" ");
            }
            for(int j=0;j<star;j++){
                System.out.print("*");
                System.out.print(" ");
            }
            if(i<n/2){
                spaces++;
                star--;
            }else {
                spaces--;
                star++;
            }
            System.out.println();
        }

    }
    public void hourglasshollowpattern(int n){
        int start=0;
        int end= n;
        for(int i=0;i<=n;i++){
            for(int j=0;j<=n;j++){
                if(i ==0 || i==n || j==start || j==end){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            start++;end--;
            System.out.println();
        }
    }
    public static void main(String[] args) {
        HourGlassPattern hgp =new HourGlassPattern();
        hgp.hourglasspattern(10);
        hgp.hourglasshollowpattern(10);
    }
}