package Class;

import java.util.Scanner;

public class NarnianAiphabetHelper {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        char letter = in.next().charAt(0);

        if ((letter >= 'A' && letter <= 'Z') || (letter >= 'a' && letter <= 'z')) {
            if (letter == 'A' || letter == 'a' || letter == 'E' || letter == 'e' || letter == 'i' || letter == 'I' || letter == 'o' || letter == 'O' || letter == 'u' || letter == 'U')
                System.out.println("vowel");

            else {
                System.out.println("Consonant");
            }
        }
        else {
            System.out.println("Not a alphabet");
        }
    }
}
