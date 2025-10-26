import java.util.Stack;

//     SPACE COMPLEXITY O(2*N) Because Pairing a Stack with Value of Pairs
// public class MinStack {
//    Stack<Pair> stack;

//    public class Pair {
//     int x, y;
//     Pair(int x, int y) {
//         this.x = x;
//         this.y = y;
//     }
// }

//     public  MinStack (){
//       stack = new Stack<>();
//     }
    
//     public void push(int x){
//     int min;
//     if(stack.isEmpty()){
//         min = x;
//     }else{
//         min = Math.min(stack.peek().y,x);
//     }
//     stack.push(new Pair(x,min));
//     }

//     public int pop(){
//        return stack.pop().x;
//     }

//     public int top(){
//         return stack.peek().x;
//     }

//     public int getMin(){
//         return stack.peek().y;
//     }

//     public static void main(String[] args) {
//         MinStack minstack =new MinStack();
//         minstack.push(10);
//         minstack.push(20);
//         minstack.push(30);
//         minstack.push(40);
//         System.out.println("peek -> "+" "+ minstack.top());
//         System.out.println("poped -> "+" "+ minstack.pop());
//         System.out.println("peek -> "+" "+ minstack.top());
//         System.out.println("getMin -> "+" "+ minstack.getMin());
//     }
// }

//     MinStack using O(N) using Mathematical Intution Encoding 

public class MinStack {
    int min=0;
    Stack<Integer> stack = new Stack<>();

   public void push(int item){
    if(stack.isEmpty()){
       min = item;
       stack.push(item);
    }
    else { 
        if(min > item){
        stack.push(2*item-min);
        min = item;
    } else stack.push(item);
   }
   }

   public void pop(){
       if (stack.isEmpty()) return;
      int val = stack.pop();
     if(val<min)
        min = 2*min-val;
     
   }

    public int top(){
      int val = stack.pop();
     if(val<min)
        min = 2*min-val;
     
        return val;
   }

   public int getMin(){
    return min;
   }


    public static void main(String[] args) {
        MinStack minstack =new MinStack();
        minstack.push(10);
          System.out.println("MIN ->"+"  " +minstack.getMin());
        minstack.push(8);
          System.out.println("MIN ->"+"  " +minstack.getMin());
        minstack.push(20);
        minstack.push(15);
         System.out.println("MIN ->"+"  " +minstack.getMin());
          System.out.println(minstack.stack);
        minstack.pop();
        minstack.pop();
        minstack.pop();
        System.out.println("MIN ->"+"  " +minstack.getMin());
        System.out.println(minstack.stack);
  
    }
}