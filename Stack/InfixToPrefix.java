import java.util.Stack;

public class InfixToPrefix {
    public int Precidence(char c){
        return switch (c) {
            case '+', '-' -> 1;
            case '*', '/' -> 2;
            case '^' -> 3;
            default -> -1;
        };
    }

    public String reverse(String str){
        int size = str.length();
        String value = "";
        for(int i=size-1;i>=0;i--) value += str.charAt(i);
       return value; 
    }


    public String conversion(String infix){
    int size = infix.length();
    String rev_infix =reverse(infix);
    String result ="";
    Stack<Character> stack = new Stack<>();
    for(int i=0;i<size;i++ ){
      char c = rev_infix.charAt(i);
      if(Character.isLetterOrDigit(c))   result += c;
      else if(c == '(') stack.push(c);
      else if(c == ')') {
        while(!stack.isEmpty() && stack.peek() != '('){
            result += stack.pop();
        }
        if(!stack.isEmpty()){
            stack.pop();
        }else{
            return "Invalid Expression";
        }
      }else{
        while(!stack.isEmpty() && stack.peek() != '(' &&  Precidence(c) < Precidence(stack.peek())){
           result +=stack.pop();
        } 
        stack.push(c);
      }

    }
    while (!stack.isEmpty()) {
        if(stack.peek() =='(')  return "Invalid Expression";                     
         result +=stack.pop();                                                                                                                                                                                
    }
       return reverse(result);
    }
    public static void main(String[] args) {
        String infix = "x+y*z/w+u";
        InfixToPrefix prefix = new InfixToPrefix();
        System.out.println( prefix.conversion(infix));
    }
}
