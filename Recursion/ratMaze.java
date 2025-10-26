import java.util.ArrayList;

public class ratMaze {
    public ArrayList<String> ratMazeProblem(int curcol,int currow, int destcol, int desrow){
        if(curcol == destcol && currow == desrow){
            ArrayList<String> al = new ArrayList<>();
            al.add("");
            return al;
        }
        if(currow>desrow || curcol > destcol){
            ArrayList<String> al = new ArrayList<>();
            return al;
        }
       ArrayList<String> al = new ArrayList<>();
       ArrayList<String> temp1 = ratMazeProblem(curcol+1, currow, destcol, desrow);
       ArrayList<String> temp2 = ratMazeProblem(curcol, currow+1, destcol, desrow);
       for(String str1:temp1){
         al.add(str1+"V");
       }
       for(String str2:temp2){
        al.add(str2+"H");
       }
       return al;
    }
    public static void main(String[] args) {
        ratMaze rm = new ratMaze();
       System.out.println( rm.ratMazeProblem(0,0,4,4));
    }
}
