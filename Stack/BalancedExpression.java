import java.util.Stack;
public class BalancedExpression{
   public Boolean check(String str){
    int size = str.length();
    Stack<Character> charStack = new Stack<>();
    for(int i=0; i<size;i++){
        char c = str.charAt(i); 
       if (c == '(' || c == '{' || c == '[' || c == '<') charStack.push(c);
        if (c == ')'){
           if('(' == charStack.peek()){
             charStack.pop();
             continue;
           }
           return false;
        } else if(c =='}'){
            if('{' == charStack.peek()){
             charStack.pop();
               continue;
           }
            return false;
        }else if (c == ']'){
             if('[' == charStack.peek()){
             charStack.pop();
               continue;
           }
            return false;
        } else if (c == '>'){
             if('<' == charStack.peek()){
             charStack.pop();
            continue;
           }
            return false;
        }
    }
       return charStack.isEmpty();
   }

    public static void main(String []args){
        BalancedExpression expression = new BalancedExpression();
       System.out.println(expression.check("((1+1)+(1+2)-[3])")); // Output: true
        System.out.println(expression.check("((1+1)+[1+2]-[3)]")); // Output: false
        System.out.println(expression.check("{[<>]}")); // Output: true
        System.out.println(expression.check("{[(])}")); // Output: false
    }
}