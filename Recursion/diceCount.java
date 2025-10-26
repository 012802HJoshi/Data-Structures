import java.util.ArrayList;

class diceCount {
    public ArrayList<String> rollDice(int num){
        if(num == 0){
            ArrayList<String> al = new ArrayList<String>();
            al.add("");
            return al;
        }
        if(num<0){
            ArrayList<String> al = new ArrayList<String>();
            return al;
        }
        ArrayList<String> L1 = new ArrayList();
      for(int i=0;i<6;i++){
        num = num - i;
        ArrayList<String> temp =rollDice(num);
        for(String str :temp){
            String number = Integer.toString(i);
            L1.add( str + number);
        }
      }
      return L1;
    }
    public static void main(){
        diceCount dc = new diceCount();
        System.out.println(dc.rollDice(10));
    }
}