import java.util.Scanner;

public class ConcentricRings {

    public static void fillRings(int[][] matrix, int layer) {
        int start = layer;
        int end = matrix.length - layer - 1;
        int value = layer + 1;

        if (start > end) {
            return;
        }

        for (int row = start; row <= end; row++) {
            for (int col = start; col <= end; col++) {
                if (row == start || col == start || row == end || col == end) {
                    matrix[row][col] = value;
                }
            }
        }

        fillRings(matrix, layer + 1);
    }

    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);
        System.out.print("Enter the number of rings (n): ");
        int n = userInput.nextInt();

        int[][] matrix = new int[n * 2][n * 2];
        fillRings(matrix, 0);

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }
}
