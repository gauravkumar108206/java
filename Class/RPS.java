package Class;

import java.util.Scanner;

public class RPS {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        String M= in.nextLine();

        switch (M){
            case "Rock":
                System.out.println("Winning move is Paper" );
                break;
            case "Paper":
                System.out.println("Winning move is Scissor");
                break;
            case "Scissor":
                System.out.println("Winning move is Rock");
                break;
        }
    }
}
