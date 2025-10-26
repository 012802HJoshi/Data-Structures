public class Fibonacci {
    public int reverseFibonaci(int n){
        if(n ==0){
           return 0;
        }
        if(n == 1){
            return 1;
        }
        return reverseFibonaci(n-1) + reverseFibonaci(n-2);
        
    }

    public void Fibonaci(int n,int i, int j){
      if(n>0){
      Fibonaci(n-1, j, i+j);
      System.out.println(j + " ");
    }
    }
 public static void main(String[] args) {
    Fibonacci fb = new Fibonacci();
    // fb.reverseFibonaci(5);
    fb.Fibonaci(7,0,1);
 }
}
