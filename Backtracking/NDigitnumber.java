import java.util.ArrayList;

public class NDigitnumber {
    public ArrayList<String> Ndigitnumber(int start, int n){
        ArrayList<String> al = new ArrayList<>();
        if(n==0){
        ArrayList<String> arl = new ArrayList<>();
         arl.add("");
         return arl;
        }
        for(int i=start;i<=9;i++){
        
        ArrayList<String> temp = Ndigitnumber(i, n-1);
        for(String s:temp){
            al.add(i+s);
        }
        }
        return al;
    }
    public static void main(String[] args) {
    NDigitnumber nd = new NDigitnumber();
    System.out.println(nd.Ndigitnumber(0,1));
    }
}
