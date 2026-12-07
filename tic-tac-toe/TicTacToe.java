import java.util.Scanner;

public class TicTacToe {
    public static void main(String[] args) {
        System.out.println("Board field numbering:");
        System.out.println(" 0 | 1 | 2 ");
        System.out.println("-----------");
        System.out.println(" 3 | 4 | 5 ");
        System.out.println("-----------");
        System.out.println(" 6 | 7 | 8 ");

        Scanner userInput = new Scanner(System.in);
        char[] board = {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '};

        char currentPlayer;
        if (Math.random() > 0.5) {
            currentPlayer = 'X';
        } else {
            currentPlayer = 'O';
        }
        System.out.println("Starting player: " + currentPlayer);

        int[][] winningCombinations = {
                {0, 1, 2},
                {3, 4, 5},
                {6, 7, 8},
                {0, 3, 6},
                {1, 4, 7},
                {2, 5, 8},
                {0, 4, 8},
                {2, 4, 6}
        };

        boolean isWin = false;
        int moveCount = 0;

        while (!isWin && moveCount < 9) {
            System.out.print("Player " + currentPlayer + ", select a field number (0-8): ");
            int field = userInput.nextInt();

            if (field < 0 || field > 8 || board[field] != ' ') {
                System.out.println("Invalid field! Try again.");
                continue;
            }

            board[field] = currentPlayer;
            moveCount++;

            System.out.println(" " + board[0] + " | " + board[1] + " | " + board[2] + " ");
            System.out.println("-----------");
            System.out.println(" " + board[3] + " | " + board[4] + " | " + board[5] + " ");
            System.out.println("-----------");
            System.out.println(" " + board[6] + " | " + board[7] + " | " + board[8] + " ");

            for (int i = 0; i < winningCombinations.length; i++) {
                int a = winningCombinations[i][0];
                int b = winningCombinations[i][1];
                int c = winningCombinations[i][2];

                if (board[a] != ' ' && board[a] == board[b] && board[b] == board[c]) {
                    isWin = true;
                    System.out.println("Winner: " + currentPlayer + "!");
                    break;
                }
            }

            if (!isWin) {
                if (currentPlayer == 'X') {
                    currentPlayer = 'O';
                } else {
                    currentPlayer = 'X';
                }
            }
        }

        if (!isWin) {
            System.out.println("It's a draw!");
        }
    }
}
