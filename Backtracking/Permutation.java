public class Permutation {
    public void Permutation_String(StringBuilder str, int index){
        if(index >=str.length()){
            System.out.println(str);
            return;
        }
          for(int i =index; i<str.length();i++){
            swap(index, i, str);
            Permutation_String(str, index+1);
            swap(i,index,str);
          }
          return;
    }

   
    public void swap(int i, int j, StringBuilder str){
           char temp = str.charAt(i);
           str.setCharAt(i, str.charAt(j));
           str.setCharAt(j, temp);
    }
    public static void main(String[] args) {
        Permutation perm = new Permutation();
        StringBuilder str = new StringBuilder("ABC");
        perm.Permutation_String(str,0);
    }
    
}
