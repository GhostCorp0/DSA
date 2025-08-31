public class PalindromeNumber {

    public static void main(String[] args) {
        System.out.println(checkPalindrome(123345));
    }

    public static boolean checkPalindrome(int n){
        int originalNumber = n;
        int reversed = 0;

        while(n != 0){
            int lastDigit = n %10;
            reversed = reversed *10 + lastDigit;
            n = n/10;
        }

        return reversed == originalNumber;
    }
}
