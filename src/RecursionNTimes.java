public class RecursionNTimes {

    public static void main(String[] args) {
        printMessage(5,"Hello Aman");
    }


    public static void printMessage(int n,String message){
        if(n<=0){
            return;
        }

        System.out.println(message);

        printMessage(n-1,message);
    }
}
