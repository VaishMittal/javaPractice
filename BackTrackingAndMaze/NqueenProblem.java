// package BackTrackingAndMaze;

public class NqueenProblem {
    public static void main(String[] args) {
        int n=4;
        boolean[][] board=new boolean[n][n];
        System.out.println(queens(board,0));
    }
// queens check the no. of possible ways to put n queens in nXn matrix and when we reach 
// to last row we will display the board
    static int queens(boolean[][] board,int row){
        if(board.length==row){
            display(board);
            System.out.println();
            return 1;
        }
        int count=0;
        for(int i=0;i<board.length;i++){
            if(isSafe(board,row,i)){
                board[row][i]=true;
               count+= queens(board,row+1);  //to print no. of wYS WE USE COUNT
               board[row][i]=false; //backtracking
            }
        }
        return count;
    }

    static boolean isSafe(boolean[][] board,int row,int col){
        //for vertical col above that queen
        for(int i=0;i<row;i++){
            if(board[i][col]){
                return false;
            }
        }
        //for left diagonal
        int leftmax=Math.min(row,col);
        for(int i=0;i<=leftmax;i++){
            if(board[row-i][col-i]){
                return false;
            }
        }
        //for right diagonal
        int rightmax=Math.min(row,board.length-col-1);
        for(int i=1;i<=rightmax;i++){
            if(board[row-i][col+i]){
                return false;
            } 
        }
        return true;
    }

    private static void display(boolean[][] board) {
        for(boolean[] row : board) {
            for(boolean element : row) {
                if (element) {
                    System.out.print("Q ");
                } else {
                    System.out.print("X ");
                }
            }
            System.out.println();
        }
    }
}
