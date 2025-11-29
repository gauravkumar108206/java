package Hw;

class Prime{
    String prime( int num ) {

        for (int i = 2; i < num; i++) {
            if (num % i == 0) {
                return " Not a prime";
            }
        }
        return "Prime";
    }

}

public class CheckPrime {
    public static void main(String[] args) {

         Prime p1  = new Prime();
         String result = p1.prime(9);
        System.out.println(result);

    }
}





