public class DecimalToBInary {

    public int decimal_to_binary(int n){
         if(n<=1){
             return 1;
         }
       return decimal_to_binary(n/2) * 10 + n%2;
    }
    public int binary_to_decimal(int n){
        if(n<=0){
            return 0;
        }
        int rem =n/10;
        int last =n%10;
       return binary_to_decimal(rem)*2 + last;
    }
    public static void main(String[] args) {
     DecimalToBInary dtb =new DecimalToBInary();
//        System.out.println(dtb.decimal_to_binary(10));
        System.out.println(dtb.binary_to_decimal(1101));
    }
}