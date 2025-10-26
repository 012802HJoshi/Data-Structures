class checkPalindrome{
    public boolean check(String str, int i, int j ){
        if(i>=j){
            return true;
        }
        if(str.charAt(i) == str.charAt(j)){
            return check(str, i+1, j-1);
        }
        return false;
    }
    public static void main(String[] args) {
        checkPalindrome cp =new checkPalindrome();
        String str ="max";
       System.out.println(cp.check(str,0,str.length()-1)); 
    }
}