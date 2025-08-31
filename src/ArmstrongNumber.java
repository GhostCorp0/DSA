
public class ArmstrongNumber {


    public static void main(String[] args) {
        System.out.println(isArmStrong(153));
    }

    public static boolean isArmStrong(int  n){
        int original = n;
        int sum = 0;

        int digits = 0;
        int temp = n;

        while(temp >0){
            digits ++;
            temp = temp/10;
        }

        temp =n;

        while(temp >0){
            int digit = temp %10;
            sum =sum + power(digit,digits);
            temp = temp/10;
        }

        return sum == original;
    }

    public static int power(int base,int exp){
        int result =1;
        for(int i=1; i <=exp;i++){
            result = result*base;
        }
        return result;
    }
}
