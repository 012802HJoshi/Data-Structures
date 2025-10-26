

public class LargestkSwap{
    private String max; 
    public void largestNumber(StringBuilder str, int k){
        if (str.toString().compareTo(max) > 0) {
            max = str.toString();
        }
        if(k==0){
            return;
        }
        for(int i=0; i<str.length()-1;i++){
            for(int j=i+1;j<str.length();j++){
                int numi = Character.getNumericValue(str.charAt(i));
                int numj = Character.getNumericValue(str.charAt(j));
                if(numj>numi){
                    swap(str, i, j);
                    largestNumber(str,k-1);
                    swap(str, i, j);
                }
            }
        }
    }

    public void swap(StringBuilder str, int i ,int j){
        char temp = str.charAt(i);
        str.setCharAt(i,str.charAt(j));
        str.setCharAt(j,temp);
    }

    public static void main(String[] args) {
        LargestkSwap lks = new LargestkSwap();
        lks.max = "0";
        StringBuilder str = new StringBuilder("129814999");
        lks.largestNumber(str,4);
        System.out.println(lks.max);
    }
}