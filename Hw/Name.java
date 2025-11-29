package Hw;

public class Name {
    public static void main(String[] args) {

        String A = "hello";
        String B = "apple";

        int A1 = A.length();
        int B1 = B.length();

        String result;

        if(A.compareTo(B) < 0){
            result = "No";
        } else {
            result  = "Yes";
        }

        String CaptialA = A.substring(0, 1).toUpperCase() + A.substring(1);

        String CaptialB = B.substring(0, 1).toUpperCase() + B.substring(1);

        System.out.println( (A1 + B1) + " " + result + " " + CaptialA + " " + CaptialB );

    }
}
