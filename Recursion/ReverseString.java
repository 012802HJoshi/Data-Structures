public class ReverseString {
    public String ReverseString (String str){
        if(str.length()==0){
            return "";
        }
        return ReverseString(str.substring(1))+str.charAt(0);
    }
    public static void main(String[] args) {
        ReverseString dtb =new ReverseString();
        System.out.println(dtb.ReverseString("Harshit"));
       }
}
