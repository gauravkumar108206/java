package Class;

import java.util.Scanner;

public class Alice {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        System.out.print("No. of houses: ");
        int n = in.nextInt();
        int[] a = new int[n];

        System.out.print("Enter no. of stairs of 5 houses: ");
        for (int i = 0; i < n; i++) {
            a[i] = in.nextInt();
        }
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (a[i] % 3 == 0){
                count++;
            }
        }
        System.out.println("No.of houses: " + count);


    }
}
