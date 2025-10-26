import java.util.Stack;
class InfixToPostfix{

    public int Precidence(char ch){
     switch(ch){
        case '+':
        case '-':
            return 1;
        case '*':
        case '/':
            return 2;
        case '^':
            return 3;
     }
     return -1;
    }

    public String convertor(String infix){                                           //"(p+q)*(m-n)"
        int size = infix.length();                                                   // 11
        String result = "";                                                          // ""
        Stack<Character> stack = new Stack<>();                                      // []       ['(']   ['(']          ['(','+']       ['(','+']      []    ['*']      ['*','(']    ['*','(']         ['*','(','-']     ['*','(','-']
        for(int i =0;i<size;i++){                                                    //      
            char c = infix.charAt(i);                                                // '('       'p'    '+'            'q'             ')'            '*'    '('        'm'         '-'               'n'               ')'
            if(Character.isLetterOrDigit(c))                                         //
            result += c;                                                             //           "p"                   "q"                                             "pq+m"                         "pq+mn"
            else if(c == '(')                                                        // 
             stack.push(c);                                                          // ['(']                                                                ['*','(']
            else if(c ==')'){                                                        //                                                 TRUE                                                                              TRUE
                while(!stack.isEmpty() && stack.peek() !='(')                        //                                                 ['(','+']                                                                         ['*','(','-']
                 result += stack.pop();                                              //                                                 "pq+"                                                                             "pq+mn-"
            stack.pop();                                                             //                                                 []                                                                                [*]
            }else{                                                                   //
                while(!stack.isEmpty() && Precidence(c) <= Precidence(stack.peek())){//                   '+' <= '('                                                                 '-' <= '('
                    result+= stack.pop();                                            //                    
                }                                                                    //
                stack.push(c);                                                       //                   ['(','+']                                    ['*']                         ['*','(','-']
            }                                                                        //

        }
        while (!stack.isEmpty()) {
            if(stack.peek() =='(')  return "Invalid Expression";                     // No Bracket should be left in the stack
        result +=stack.pop();                                                        //                                                                                                                                      "pq+mn-*"
        }
        return result;
    }
    public static void main(String[] args){
        String infix = "(p+q)*(m-n)";
        InfixToPostfix postfix = new InfixToPostfix();
       System.out.println(postfix.convertor(infix));
    }
}

