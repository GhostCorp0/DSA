public class SumNNumbersUsingRecursion {

    public static void main(String[] args) {
        System.out.println(sumOfNumber(3));
    }

    public static int sumOfNumber(int n){
        if(n ==1){
            return 1;
        }

        return n + sumOfNumber(n -1);
    }
}
