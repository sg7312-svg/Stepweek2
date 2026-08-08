import java.util.Random;
import java.util.Scanner;

public class RockPaperScissors {

    public static String playRound(String playerMove, String computerMove) {

        if (playerMove.equalsIgnoreCase(computerMove)) {
            return "Draw";
        }

        if ((playerMove.equalsIgnoreCase("Rock") && computerMove.equalsIgnoreCase("Scissors")) ||
            (playerMove.equalsIgnoreCase("Paper") && computerMove.equalsIgnoreCase("Rock")) ||
            (playerMove.equalsIgnoreCase("Scissors") && computerMove.equalsIgnoreCase("Paper"))) {
            return "Player Wins";
        }

        return "Computer Wins";
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        String[] moves = {"Rock", "Paper", "Scissors"};

        int rounds = 5;
        int wins = 0, losses = 0, draws = 0;

        String[][] resultTable = new String[rounds][4];

        for (int i = 0; i < rounds; i++) {

            System.out.println("\nRound " + (i + 1));
            System.out.print("Enter your move (Rock/Paper/Scissors): ");
            String playerMove = sc.next();

            String computerMove = moves[random.nextInt(3)];

            String result = playRound(playerMove, computerMove);

            resultTable[i][0] = String.valueOf(i + 1);
            resultTable[i][1] = playerMove;
            resultTable[i][2] = computerMove;
            resultTable[i][3] = result;

            System.out.println("Computer Move: " + computerMove);
            System.out.println(result);

            if (result.equals("Player Wins"))
                wins++;
            else if (result.equals("Computer Wins"))
                losses++;
            else
                draws++;
        }

        System.out.println("\n----- Final Summary -----");
        System.out.println("Round\tPlayer\tComputer\tResult");

        for (int i = 0; i < rounds; i++) {
            System.out.println(resultTable[i][0] + "\t" +
                    resultTable[i][1] + "\t" +
                    resultTable[i][2] + "\t\t" +
                    resultTable[i][3]);
        }

        double winPercentage = (wins * 100.0) / rounds;

        System.out.println("\nWins: " + wins);
        System.out.println("Losses: " + losses);
        System.out.println("Draws: " + draws);
        System.out.printf("Win Percentage: %.2f%%\n", winPercentage);

        sc.close();
    }
}