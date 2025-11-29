package Hw;

import java.util.*;

public class MissingRange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = 6;
        Set<Integer> givenSet = new HashSet<>();
        System.out.println("Enter " + n + " numbers:");
        for (int i = 0; i < n; i++) {

            givenSet.add(sc.nextInt());
        }

        Set<Integer> fullSet = new HashSet<>();
        for (int i = 1; i <= 10; i++) {
            fullSet.add(i);
        }

        fullSet.removeAll(givenSet);

        System.out.println("Missing numbers: " + fullSet);
    }
}

