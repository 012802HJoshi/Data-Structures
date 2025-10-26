import java.util.ArrayList;

public class stairClimbing {
    public ArrayList<String> stair(int n){
        if(n==0){
            ArrayList<String> list = new ArrayList<>();
            list.add("");
            return list;
        }
        if(n<0){
            ArrayList<String> list = new ArrayList<>();
            return list;
        }
        ArrayList<String> al = new ArrayList<>();
        ArrayList<String> st1 = stair(n-1);
        ArrayList<String> st2 = stair(n-2);
        for(String s1:st1){
            al.add(s1+"1");
        }
        for(String s2:st2){
            al.add(s2+"2");
        }
        return al;
    }
    public static void main(String[] args){
    stairClimbing sc = new stairClimbing();
    System.out.println(sc.stair(4));
    }
}