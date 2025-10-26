import java.util.Stack;

class ReverseString{
    public String via_stack(String str){
      Stack<Character> charstack = new Stack<>();
      String temp ="";
      int size = str.length() ;
      for(int i=0; i<size;i++){
        charstack.push(str.charAt(i));
      }
      for(int i=0;i<size;i++){
       temp += charstack.pop();
      }
      return temp;
    }
    public static void main(String[] args) {
        String str ="harshit";
        ReverseString rs = new ReverseString();
        System.out.println(rs.via_stack(str));
    }
}