package Class;

import java.util.Scanner;

public class charity {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        int n = in.nextInt();
        int sum = 0;

        for (int i = 0; i < n; i++) {
            sum = sum + i*i;
        }
        System.out.println("Total cions: " + sum);

    }
}
