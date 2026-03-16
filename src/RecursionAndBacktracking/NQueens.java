public class NQueens {
    public static void main(String[] args) {
        int n = 4;
        int[][] board = new int[n][n];

        System.out.println("All solutions for 4-Queens problem:");
        solveNQueens(board, 0);
    }

    public static void solveNQueens(int[][] board, int row) {
        int n = board.length;
        if (row == n) { // All queens placed
            printBoard(board);
            System.out.println();
            return;
        }

        for (int col = 0; col < n; col++) {
            if (isSafe(board, row, col)) {
                board[row][col] = 1; // Place queen
                solveNQueens(board, row + 1);
                board[row][col] = 0; // Backtrack
            }
        }
    }

    public static boolean isSafe(int[][] board, int row, int col) {
        int n = board.length;

        // Check column
        for (int i = 0; i < row; i++) {
            if (board[i][col] == 1) return false;
        }

        // Check left diagonal
        for (int i = row-1, j = col-1; i >=0 && j >=0; i--, j--) {
            if (board[i][j] == 1) return false;
        }

        // Check right diagonal
        for (int i = row-1, j = col+1; i >=0 && j < n; i--, j++) {
            if (board[i][j] == 1) return false;
        }

        return true;
    }

    public static void printBoard(int[][] board) {
        for (int[] row : board) {
            for (int cell : row) {
                System.out.print(cell == 1 ? "Q " : ". ");
            }
            System.out.println();
        }
    }
}