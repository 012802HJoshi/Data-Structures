public class Josephus {
    public int josephusProblem(int N,int k){
        if(N ==1){
            return 1;
        }
        return josephusProblem(N-1,N%k)+1;
    }
    public static void main(String[] args) {
        Josephus j = new Josephus();
       System.out.println(j.josephusProblem(5,2));
    }
}
