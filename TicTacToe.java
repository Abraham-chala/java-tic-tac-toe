import java.util.Scanner;

/**
 * Console Tic-Tac-Toe for two players.
 */
public class TicTacToe {
    static char[][] board = new char[3][3];

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        initBoard();
        char currentPlayer = 'X';

        System.out.println("=== Tic-Tac-Toe ===");
        printBoard();

        while (true) {
            System.out.printf("Player %c, enter row and column (1-3, e.g. 2 2): ", currentPlayer);
            String[] parts = scanner.nextLine().trim().split("\\s+");

            if (parts.length != 2) {
                System.out.println("Invalid input. Please enter two numbers separated by a space.");
                continue;
            }

            int row, col;
            try {
                row = Integer.parseInt(parts[0]) - 1;
                col = Integer.parseInt(parts[1]) - 1;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter numbers.");
                continue;
            }

            if (row < 0 || row > 2 || col < 0 || col > 2) {
                System.out.println("Out of range. Use values between 1 and 3.");
                continue;
            }

            if (board[row][col] != ' ') {
                System.out.println("That cell is already taken.");
                continue;
            }

            board[row][col] = currentPlayer;
            printBoard();

            if (checkWin(currentPlayer)) {
                System.out.printf("Player %c wins!%n", currentPlayer);
                break;
            }

            if (isBoardFull()) {
                System.out.println("It's a draw!");
                break;
            }

            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        }

        scanner.close();
    }

    private static void initBoard() {
        for (char[] row : board) java.util.Arrays.fill(row, ' ');
    }

    private static void printBoard() {
        System.out.println();
        for (int i = 0; i < 3; i++) {
            System.out.printf(" %c | %c | %c %n", board[i][0], board[i][1], board[i][2]);
            if (i < 2) System.out.println("---+---+---");
        }
        System.out.println();
    }

    private static boolean checkWin(char player) {
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == player && board[i][1] == player && board[i][2] == player) return true;
            if (board[0][i] == player && board[1][i] == player && board[2][i] == player) return true;
        }
        if (board[0][0] == player && board[1][1] == player && board[2][2] == player) return true;
        if (board[0][2] == player && board[1][1] == player && board[2][0] == player) return true;
        return false;
    }

    private static boolean isBoardFull() {
        for (char[] row : board)
            for (char cell : row)
                if (cell == ' ') return false;
        return true;
    }
}
