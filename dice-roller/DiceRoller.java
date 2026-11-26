import java.util.Scanner;

public class DiceRoller {
    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);

        System.out.println("Game instructions:");
        System.out.println("(s)how - displays all roll results");
        System.out.println("(r)oll - rolls the dice again and saves the result");
        System.out.println("(e)xit - exits the program");

        int[][] results = new int[1000][2];
        String input = "";
        int i = 0;

        do {
            input = userInput.next();

            if (input.equals("s") || input.equals("show")) {
                for (int j = 0; j < i; j++) {
                    System.out.println(results[j][0] + " " + results[j][1]);
                }
            }

            if (input.equals("r") || input.equals("roll")) {
                int die1 = (int) (Math.random() * 6) + 1;
                int die2 = (int) (Math.random() * 6) + 1;
                results[i][0] = die1;
                results[i][1] = die2;
                i++;
            }
        } while (!input.equals("e") && !input.equals("exit"));
    }
}
