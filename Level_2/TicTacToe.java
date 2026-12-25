package Level_2;

import java.util.Scanner;

public class TicTacToe {

    static char[][] board = new char[3][3];

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' ';
            }
        }

        char currentPlayer = 'X';
        boolean gameOver = false;

        System.out.println("===== TIC TAC TOE GAME =====");

        while (!gameOver) {

            printBoard();

            System.out.println("Player " + currentPlayer + "'s turn");

            System.out.print("Enter row (1-3): ");
            int row = sc.nextInt();

            System.out.print("Enter column (1-3): ");
            int col = sc.nextInt();

            if (row < 1 || row > 3 || col < 1 || col > 3) {
                System.out.println("Invalid position. Try again.");
                continue;
            }

            if (board[row - 1][col - 1] != ' ') {
                System.out.println("This position is already occupied. Try again.");
                continue;
            }

            board[row - 1][col - 1] = currentPlayer;

            if (checkWinner(currentPlayer)) {
                printBoard();
                System.out.println("Player " + currentPlayer + " wins!");
                gameOver = true;
            } else if (isDraw()) {
                printBoard();
                System.out.println("Game is a draw!");
                gameOver = true;
            } else {
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }
        }

        sc.close();
    }

    public static void printBoard() {

        System.out.println();

        for (int i = 0; i < 3; i++) {
            System.out.println(" " + board[i][0] + " | " + board[i][1] + " | " + board[i][2]);

            if (i < 2) {
                System.out.println("---|---|---");
            }
        }

        System.out.println();
    }

    public static boolean checkWinner(char player) {

        for (int i = 0; i < 3; i++) {
            if (board[i][0] == player &&
                board[i][1] == player &&
                board[i][2] == player) {
                return true;
            }

            if (board[0][i] == player &&
                board[1][i] == player &&
                board[2][i] == player) {
                return true;
            }
        }

        if (board[0][0] == player &&
            board[1][1] == player &&
            board[2][2] == player) {
            return true;
        }

        if (board[0][2] == player &&
            board[1][1] == player &&
            board[2][0] == player) {
            return true;
        }

        return false;
    }

    public static boolean isDraw() {

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }

        return true;
    }
}
