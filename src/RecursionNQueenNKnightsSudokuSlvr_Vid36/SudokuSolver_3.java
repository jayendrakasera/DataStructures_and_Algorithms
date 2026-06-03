package RecursionNQueenNKnightsSudokuSlvr_Vid36;

public class SudokuSolver_3 {
    public static void main(String[] args) {
// Leet code Ques no.37 Sudoku solver https://leetcode.com/problems/sudoku-solver/
        int[][] board = new int[][]{ {3, 0, 6, 5, 0, 8, 4, 0, 0},
                {5, 2, 0, 0, 0, 0, 0, 0, 0},
                {0, 8, 7, 0, 0, 0, 0, 3, 1},
                {0, 0, 3, 0, 1, 0, 0, 8, 0},
                {9, 0, 0, 8, 6, 3, 0, 0, 5},
                {0, 5, 0, 0, 9, 0, 6, 0, 0},
                {1, 3, 0, 0, 0, 0, 2, 5, 0},
                {0, 0, 0, 0, 0, 0, 0, 7, 4},
                {0, 0, 5, 2, 0, 6, 3, 0, 0}
        };
       // System.out.println(solveSudoku(board)); // not works

        if (solveSudoku(board)){
            display(board);
        }else {
            System.out.println("Cannot solve");
        }
    }
    static boolean solveSudoku (int[][] board){
        int n = board.length;
        int row = -1;
        int col = -1;

        boolean emptyLeft = true;

        // This is how we are replacing the r,c from arguments
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] == 0){
                    row = i;
                    col = j;
                    emptyLeft = false;
                    break;
                }
            }
            // if you found some empty element in row, then break
            if (emptyLeft == false){
                break;
            }
        }
        if (emptyLeft == true){
            return true;
            // sudoku solved
        }

        // backtrack
        for (int number = 1; number <= 9; number++) {
            if (isSafe(board, row, col, number)){
                board[row][col] = number;
                if (solveSudoku(board)){
                    // found the answer
                    return true;
                } else {
                    // backtrack
                    board[row][col] = 0;
                }
            }
        }
        return false;
    }

    private static void display(int[][] board){
        for (int[] row : board){
            for(int num : row){
                System.out.print(num + " ");
            }
            System.out.println();
        }
    }

    private static boolean isSafe(int[][] board, int row, int col, int num){
        // check the row
        for (int i = 0; i < board.length; i++) {
            // check if the number is in the row
            if (board[row][col] == num){
                return false;
            }
        }

        // check the col
        for (int[] nums :board) {
            // check if the number is in the col
            if (nums[col] == num){
                return false;
            }
        }

        int sqrt = (int) (Math.sqrt(board.length));
        int rowStart = row - row % sqrt;
        int colStart = col - col % sqrt;

        for (int r = rowStart; r < rowStart+sqrt ; r++) {
            for (int c = colStart; c< colStart + sqrt; c++){
                if (board[r][c] == num){
                    return false;
                }
            }
        }
            return true;
    }


    // Pasted this code on LeetCode through chatGPT
    /*class Solution {
        public void solveSudoku(char[][] board) {
            solve(board);
        }

        private boolean solve(char[][] board) {
            for (int row = 0; row < 9; row++) {
                for (int col = 0; col < 9; col++) {

                    if (board[row][col] == '.') { // empty cell
                        for (char num = '1'; num <= '9'; num++) {

                            if (isValid(board, row, col, num)) {
                                board[row][col] = num; // place num

                                if (solve(board)) {
                                    return true;     // solved
                                }

                                board[row][col] = '.'; // backtrack
                            }
                        }
                        return false; // no number fits → backtrack
                    }
                }
            }
            return true; // whole board filled
        }

        private boolean isValid(char[][] board, int row, int col, char num) {
            // Check row, column, and 3x3 box
            for (int i = 0; i < 9; i++) {
                if (board[row][i] == num) return false;        // row
                if (board[i][col] == num) return false;        // column
            }

            int r = (row / 3) * 3; // start of subgrid
            int c = (col / 3) * 3;

            for (int i = r; i < r + 3; i++) {
                for (int j = c; j < c + 3; j++) {
                    if (board[i][j] == num) return false;
                }
            }

            return true;
        }
    }
*/
}
