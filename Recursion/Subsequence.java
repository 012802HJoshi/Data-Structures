import java.util.ArrayList;

public class Subsequence {
  public ArrayList<String> subsequencestringRecursion(String str){
   if(str.length()==0){
    ArrayList<String> s1 =new ArrayList<>();
    s1.add("");
    return s1;
   }
   char current = str.charAt(0);
   String rem = str.substring(1);
   ArrayList<String> temp =subsequencestringRecursion(rem);
   ArrayList<String> result = new ArrayList<>(temp);
   for(String str2:temp){
        result.add(current+str2);
   }
   return result;
  }


  public ArrayList<String> subsequencestring(String str)
  {
   ArrayList<String> al = new ArrayList<>();
   for(int i=0;i<str.length();i++){
    if(al.size()==0){
      al.add("");
      
    }
    int len=al.size();
    for(int j=0;j<len;j++){
      String s1 =  al.get(j) + str.charAt(i);
      if(!al.contains(s1)){
        al.add(s1);
      }
    }
   } 
   return al;
  }
  public static void main(String[] args) {
    Subsequence ss =new Subsequence();
    ArrayList<String> s1=ss.subsequencestring("Ravi");
    // ArrayList<String> s1=ss.subsequencestringRecursion("Ravi");
    System.out.println(s1);
  }
}
