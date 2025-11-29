package Class;

import java.util.Scanner;

public class EvenNumbers {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        int[] arr = new int[5];

        System.out.print("Input 5 elements: ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] =  in.nextInt();
        }

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0 ){
                System.out.print("Even number: " + arr[i] + " ");

            }

        }

        }

}
