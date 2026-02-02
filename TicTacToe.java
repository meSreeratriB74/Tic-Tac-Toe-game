import java.util.Scanner;

class TicTacToe {
    static char[][] board = {
        {'1','2','3'},
        {'4','5','6'},
        {'7','8','9'}
    };

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        char player = 'X';
        int moves = 0;

        while (true) {
            printBoard();
            System.out.print("Player " + player + ", enter position (1-9): ");
            int pos = sc.nextInt();

            if (!placeMove(pos, player)) {
                System.out.println("Invalid move, try again.");
                continue;
            }

            moves++;

            if (checkWin(player)) {
                printBoard();
                System.out.println("Player " + player + " wins!");
                break;
            }

            if (moves == 9) {
                printBoard();
                System.out.println("It's a draw!");
                break;
            }

            player = (player == 'X') ? 'O' : 'X';
        }
    }

    static void printBoard() {
        System.out.println();
        for (int i = 0; i < 3; i++) {
            System.out.println(" " + board[i][0] + " | " + board[i][1] + " | " + board[i][2]);
            if (i < 2) System.out.println("---|---|---");
        }
        System.out.println();
    }

    static boolean placeMove(int pos, char player) {
        if (pos < 1 || pos > 9) 
            return false;

        int row = (pos - 1) / 3;
        int col = (pos - 1) % 3;

        if (board[row][col] == 'X' || board[row][col] == 'O')
            return false;

        board[row][col] = player;
        return true;
    }

    static boolean checkWin(char p) {
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == p && board[i][1] == p && board[i][2] == p) 
                return true;
            if (board[0][i] == p && board[1][i] == p && board[2][i] == p) 
                return true;
        }

        if (board[0][0] == p && board[1][1] == p && board[2][2] == p) 
            return true;
        if (board[0][2] == p && board[1][1] == p && board[2][0] == p) 
            return true;

        return false;
    }
}
