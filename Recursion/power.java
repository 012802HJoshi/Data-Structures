public class power {
    public int powerRecursion(int n, int pow){
        if(pow <=1){
            return n;
        }
        return powerRecursion(n,pow-1)*2;
    }
    public static void main(String[] args) {
        power p = new power();
        System.out.println(p.powerRecursion(2,5)); 
    }
}