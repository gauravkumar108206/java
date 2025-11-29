package Class;


import java.util.Scanner;

public class Arithmetic {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int a = in.nextInt();
        int b = in.nextInt();

        int sum = a + b ;
        int subtract = a - b;
        int multiply = a * b;
        float divide =  a / b;
        int modulo = a % b;
        System.out.println("sum: " + sum);
        System.out.println("subtract: " + subtract);
        System.out.println("multiply: " + multiply);
        System.out.println("divide: "  + divide);
        System.out.println("Modulo:"  + modulo);
    }
}

