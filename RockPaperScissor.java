import java.util.Random;
import java.util.Scanner;

public class RockPaperScissor {
    public static void main(String[] args) {

        String[] choice = { "Rock", "Paper", "Scissor" };

        Random randomNumer = new Random();

        Scanner sc = new Scanner(System.in);

        System.out.println("rules 1=Rock , 2=Paper and 3=Scissor");

        System.out.println("Lets start the game Rock,Paper and Scissor");
        System.out.println("your turn");

        if (!sc.hasNextInt()) {
            System.out.println("❌ Invalid input! you cant type letters.");
            return;
        }
        int yourFirstTurn = sc.nextInt();

        if (yourFirstTurn < 1 || yourFirstTurn > 3) {
            System.out.println("❌ Invalid input! You can only enter 1, 2, or 3.");
            return;
        }

        System.out.println("Computer first turn");

        int computerFirstTurn = randomNumer.nextInt(3) + 1;

        System.out.println("your's choice : " + choice[yourFirstTurn - 1] + " and " + "computer's choice : "
                + choice[computerFirstTurn - 1]);

        if (yourFirstTurn == computerFirstTurn) {
            System.out.println("Its a draw");
        } else if (yourFirstTurn == 1 && computerFirstTurn == 3 ||
                yourFirstTurn == 2 && computerFirstTurn == 1 ||
                yourFirstTurn == 3 && computerFirstTurn == 2) {
            System.out.println("You are a winner");
        } else {
            System.out.println("computer is winner");
        }

    }
}