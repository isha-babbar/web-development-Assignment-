package backtracking;

import java.util.Scanner;

public class N_Queen {
    // That variable share with complete code & all Function: 
    static int count = 0; // share with everywhere at same reference.

    // // print cheess board:
    public static void printBoard(char[][]chessBoard) {
        int n = chessBoard.length;
        for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    System.out.print(chessBoard[i][j]);
                }
                System.out.println();
            }
            System.out.println();
    }

    public static void main(String args[]) {
        Scanner user = new Scanner(System.in); 
        System.out.print("Enter the Value of N: ");
        int n = user.nextInt(); 
        System.out.println("Chess Board Size is: " + n + " * " + n);
        System.out.println();
        char[][] chessBoard = new char[n][n];

        // Fill All Cells with X character
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                // board[i][j] = 'X';
                chessBoard[i][j] = '#';
            }
        }

        nqueen(chessBoard, 0);
        System.out.println("Total Possible Solution: " + count);
    }

    public static void nqueen(char[][] chessBoard, int row) {
        int n = chessBoard.length;

        // base-case
        if (row == n) {
            count++; 
            printBoard(chessBoard);
            return;
        }
        for (int j = 0; j < n; j++) {
            if (isSafe(chessBoard, row, j)) {
                chessBoard[row][j] = 'Q';
                nqueen(chessBoard, row + 1);
                // board[row][j] = 'X'; // backtracking to fill again a row with X
                chessBoard[row][j] = '#'; // backtracking to fill again a row with X

            }
        }
    }

    public static boolean isSafe(char[][] chessBoard, int row, int col) {
        int n = chessBoard.length;
        // firstly check a particular row:
        for (int j = 0; j < n; j++) {
            if (chessBoard[row][j] == 'Q')
                return false;
        }

        // second check coloum:
        for (int i = 0; i < n; i++) {
            if (chessBoard[i][col] == 'Q')
                return false;
        }

        // check north east:
        int i = row;
        int j = col;
        while (i >= 0 && j < n) {
            if (chessBoard[i][j] == 'Q')
                return false;
            i--;
            j++;
        }

        // check south east:
        i = row;
        j = col;
        while (i < n && j < n) {
            if (chessBoard[i][j] == 'Q')
                return false;
            i++;
            j++;
        }
        // check south west;
        i = row; 
        j = col; 
        while (i < n && j >= 0) {
            if (chessBoard[i][j] == 'Q')
                return false;
            i++;
            j--; // because diagnoal j backword jara piche ki taraf
        }
        // check north west;
        i = row; 
        j = col;
        while (i >= 0 && j >= 0) {
            if (chessBoard[i][j] == 'Q')
                return false;
            i--;
            j--; // because diagnoal j backword jara piche ki taraf
        }

        return true; // agar khuch nahi hora to safe hai return true; yes place queen

    }

}
