

public class Permutation {
    public void permutationRec(String str,String output){
        if(str.length()==0){
           System.out.println(output);
           return;
        }
        for(int i=0;i<str.length();i++){
            char current = str.charAt(i);
            String temp = str.substring(0, i)+str.substring(i+1);
            permutationRec(temp,output+current);
        }
    }
    public static void main(String[] args) {
        Permutation perm =new Permutation();
        perm.permutationRec("ABC","");
    }
    
}
