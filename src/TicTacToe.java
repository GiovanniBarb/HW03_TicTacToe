import java.util.Scanner;

public class TicTacToe {

    private static final int ROW = 3;
    private static final int COL = 3;
    private static String[][] board = new String[ROW][COL];

    public static void main(String[] args) {

        // Create Scanner and replay variable
        // Clear the board and set player to X
        // Display the board
        // Get and validate the player's move
        // Place the player's symbol
        // Check for a win or tie
        // Switch players
        // Ask if players want to play again

        Scanner console = new Scanner(System.in);
        boolean playAgain = true;

        while (playAgain) {

            clearBoard();
            String player = "X";
            boolean gameOver = false;

            while (!gameOver) {

                display();
                System.out.println("Player " + player + "'s turn.");

                int rowMove;
                int colMove;
                boolean valid = false;

                while (!valid) {
                    rowMove = SafeInput.getRangedInt(console,
                            "Enter row", 1, ROW) - 1;

                    colMove = SafeInput.getRangedInt(console,
                            "Enter column", 1, COL) - 1;

                    if (isValidMove(rowMove, colMove)) {
                        board[rowMove][colMove] = player;
                        valid = true;
                    } else {
                        System.out.println("Invalid move! Position is occupied.");
                    }
                }

                if (isWin(player)) {
                    display();
                    System.out.println("Player " + player + " wins!");
                    gameOver = true;
                } else if (isTie()) {
                    display();
                    System.out.println("It's a tie!");
                    gameOver = true;
                } else {
                    if (player.equals("X")) {
                        player = "O";
                    } else {
                        player = "X";
                    }
                }
            }

            playAgain = SafeInput.getYNConfirm(console,
                    "Would you like to play again?");
        }

        System.out.println("Thanks for playing!");
    }

    private static void clearBoard() {
        for (int row = 0; row < ROW; row++) {
            for (int col = 0; col < COL; col++) {
                board[row][col] = " ";
            }
        }
    }

    private static void display() {
        System.out.print("   ");
        for (int col = 1; col <= COL; col++) {
            System.out.print("  " + col + " ");
        }
        System.out.println();

        for (int row = 0; row < ROW; row++) {
            System.out.print(" " + (row + 1) + " | ");
            for (int col = 0; col < COL; col++) {
                System.out.print(board[row][col] + " | ");
            }
            System.out.println();
        }
    }

    private static boolean isValidMove(int row, int col) {
        return board[row][col].equals(" ");
    }

    private static boolean isRowWin(String player) {
        for (int row = 0; row < ROW; row++) {
            boolean win = true;
            for (int col = 0; col < COL; col++) {
                if (!board[row][col].equals(player)) {
                    win = false;
                }
            }
            if (win) {
                return true;
            }
        }
        return false;
    }

    private static boolean isColWin(String player) {
        for (int col = 0; col < COL; col++) {
            boolean win = true;
            for (int row = 0; row < ROW; row++) {
                if (!board[row][col].equals(player)) {
                    win = false;
                }
            }
            if (win) {
                return true;
            }
        }
        return false;
    }

    private static boolean isDiagnalWin(String player) {
        boolean diagonal1 = true;
        boolean diagonal2 = true;

        for (int i = 0; i < ROW; i++) {
            if (!board[i][i].equals(player)) {
                diagonal1 = false;
            }
            if (!board[i][COL - 1 - i].equals(player)) {
                diagonal2 = false;
            }
        }
        return diagonal1 || diagonal2;
    }

    private static boolean isWin(String player) {
        return isRowWin(player) || isColWin(player)
                || isDiagnalWin(player);
    }

    private static boolean isTie() {
        boolean full = true;


        for (int row = 0; row < ROW; row++) {
            for (int col = 0; col < COL; col++) {
                if (board[row][col].equals(" ")) {
                    full = false;
                }
            }
        }

        if (full) {
            return true;
        }


        for (int row = 0; row < ROW; row++) {
            boolean hasX = false;
            boolean hasO = false;

            for (int col = 0; col < COL; col++) {
                if (board[row][col].equals("X")) {
                    hasX = true;
                }
                if (board[row][col].equals("O")) {
                    hasO = true;
                }
            }
            if (!hasX || !hasO) {
                return false;
            }
        }


        for (int col = 0; col < COL; col++) {
            boolean hasX = false;
            boolean hasO = false;

            for (int row = 0; row < ROW; row++) {
                if (board[row][col].equals("X")) {
                    hasX = true;
                }
                if (board[row][col].equals("O")) {
                    hasO = true;
                }
            }
            if (!hasX || !hasO) {
                return false;
            }
        }

        boolean diag1X = false;
        boolean diag1O = false;
        boolean diag2X = false;
        boolean diag2O = false;

        for (int i = 0; i < ROW; i++) {

            if (board[i][i].equals("X")) {
                diag1X = true;
            }
            if (board[i][i].equals("O")) {
                diag1O = true;
            }

            if (board[i][COL - 1 - i].equals("X")) {
                diag2X = true;
            }
            if (board[i][COL - 1 - i].equals("O")) {
                diag2O = true;
            }
        }

        return diag1X && diag1O && diag2X && diag2O;
    }
}